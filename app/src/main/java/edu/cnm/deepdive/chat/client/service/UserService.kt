package edu.cnm.deepdive.chat.client.service

import android.app.Activity
import edu.cnm.deepdive.chat.client.model.domain.User
import java.util.concurrent.CompletableFuture

/**
 * Viewmodel-facing user service that exposes authentication operations through [CompletableFuture].
 */
interface UserService {

    /**
     * Starts or restores the current user sessions.
     *
     * @param activity host activity required for Google credential flow.
     * @retun [CompletableFuture] that completes with the authenticated [User].
     *
     */
    fun signIn(activity: Activity): CompletableFuture<User>

    /**
     * Clears the current user session
     *
     * @return [CompletableFuture]that completes after sign-out finishes.
     */
    fun signOut(): CompletableFuture<Void?>

}