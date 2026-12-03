package edu.cnm.deepdive.chat.client.viewmodel

import android.app.Activity
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import edu.cnm.deepdive.chat.client.model.domain.User
import edu.cnm.deepdive.chat.client.service.UserService
import jakarta.inject.Inject

@HiltViewModel
class UserViewModel @Inject constructor(private val userService: UserService) : ViewModel() {

    val user: LiveData<User?>
        field: MutableLiveData<User?> = MutableLiveData(null)
    val throwable: LiveData<Throwable?>
        field: MutableLiveData<Throwable?> = MutableLiveData(null)

    /**
     * Initiates the user sign-in flow using the supplied host activity. If successful,
     * the resulting [User] is stored in the [user] property. Otherwise, any exception is
     * logged and published via the [throwable] property.
     *
     * @param activity host activity required to launch or restore the authentication flow.
     */
    fun signIn(activity: Activity) {
        TODO("Not yet implemented")
    }

    /**
     * Initiates sign-out process declared by [UserService]. On completion (successful or not)
     * [user] will hold a value of `null`; any [Throwable] is logged and published via the
     * [throwable].
     */
    fun signOut() {
        TODO("Not yet implemented")
    }

    /**
     *Uses [Log.e][android.util.Log] to log [throwable] and then puts the same object into
     * [throwable] property.
     *
     * @param throwable [Throwable] produced by a sign-in or a sign-out operation.
     */
    private fun postThrowable(throwable: Throwable): Void? {
        TODO("Not yet implemented")

    }

}