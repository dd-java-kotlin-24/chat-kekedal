package edu.cnm.deepdive.chat.client.service.session


import android.app.Activity
import edu.cnm.deepdive.chat.client.model.domain.User
import kotlinx.coroutines.flow.StateFlow

/**
 * Coordinates authentication session state and token-backed acces to authenticated services.
 */
interface SessionManager {

    /**
     * Emits the current signed-in or signed-out session snapshot.
     */
    val state: StateFlow<SessionState>

    /**
     * Returns the current signed-in [user], if any.
     */
    val currentUser: User?

    /**
     * Establishes a session using a silent sign-in when possible, falling back to instant
     * sign-in.
     *
     * @param activity the host activity required by the auth implementation.
     * @return the authenticated [User] associated with the current session.
     */
    suspend fun signIn(activity: Activity): User

    /**
     * Returns a valid bearer authorization header for the current session, refreshing the token
     * if required.
     *
     * @param activity the host [Activity] required if token refresh needs user-visible credential
     * acquisition.
     *
     * @return an "Authorization" header value including the "bearer" prefix and the current ID
     * token.
     */
    suspend fun getAuthorizationHeader(activity: Activity): String

    /**
     * Clears the current session and any backing provider credential state.
     */
    suspend fun signOut()

}