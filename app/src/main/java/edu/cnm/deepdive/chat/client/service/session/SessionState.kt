package edu.cnm.deepdive.chat.client.service.session

import edu.cnm.deepdive.chat.client.model.auth.AuthCredential
import edu.cnm.deepdive.chat.client.model.domain.User

sealed interface SessionState {

    data object SignedOut: SessionState

    data class SignedIn(
        val user: User,
        val credential: AuthCredential
    ) : SessionState

}