package edu.cnm.deepdive.chat.client.service.session

import android.app.Activity
import androidx.credentials.exceptions.NoCredentialException
import edu.cnm.deepdive.chat.client.model.domain.User
import edu.cnm.deepdive.chat.client.service.auth.AuthRepository
import edu.cnm.deepdive.chat.client.service.auth.TokenParser
import jakarta.inject.Inject
import jakarta.inject.Singleton
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock

@Singleton
class SessionManagerImpl @Inject constructor(
    private val authRepository: AuthRepository,
    private val tokenParser: TokenParser,
) : SessionManager {

    private val sessionMutex = Mutex()
    private val mutableState = MutableStateFlow<SessionState>(SessionState.SignedOut)

    override val state: StateFlow<SessionState> = mutableState.asStateFlow()

    override val currentUser: User?
        get() = (state.value as? SessionState.SignedIn)?.user

    override suspend fun signIn(activity: Activity): User =
        sessionMutex.withLock {
            val credential = try {
                authRepository.signInQuickly(activity)
            } catch (e: AuthRepository.SignInRequiredException) {
                when (val cause = e.cause) {
                    is CancellationException -> throw cause
                    is NoCredentialException -> authRepository.signIn(activity)
                    else -> throw e
                }
            }
            val name = tokenParser.extractName(credential.idToken)
            require(name.isNotBlank()) { "Google ID token has no usable display name" }
            val user = User(
                displayName = name,
                avatar = tokenParser.extractAvatarUrl(credential.idToken),
            )
            mutableState.value = SessionState.SignedIn(user, credential)
            user
        }

    override suspend fun getAuthorizationHeader(activity: Activity): String =
        sessionMutex.withLock {
            val session = mutableState.value as? SessionState.SignedIn
                ?: throw AuthRepository.SignInRequiredException(
                    "Sign-in required",
                    IllegalStateException("No active session"),
                )
            val credential = authRepository.refreshToken(activity, session.credential)
            if (credential.subject != session.credential.subject) {
                throw AuthRepository.SignInRequiredException(
                    "Sign-in required",
                    IllegalStateException("Refreshed credential belongs to a different account"),
                )
            }
            mutableState.value = session.copy(credential = credential)
            "Bearer ${credential.idToken}"
        }

    override suspend fun signOut() = sessionMutex.withLock {
        mutableState.value = SessionState.SignedOut
        authRepository.signOut()
    }
}
