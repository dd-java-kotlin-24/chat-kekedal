package edu.cnm.deepdive.chat.client.controller

import android.os.Bundle
import android.view.LayoutInflater
import android.view.Menu
import android.view.MenuInflater
import android.view.MenuItem
import android.view.View
import android.view.ViewGroup
import androidx.core.view.MenuProvider
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.lifecycle.Lifecycle
import androidx.navigation.fragment.findNavController
import dagger.hilt.android.AndroidEntryPoint
import edu.cnm.deepdive.chat.client.R
import edu.cnm.deepdive.chat.client.databinding.FragmentChatBinding
import edu.cnm.deepdive.chat.client.viewmodel.UserViewModel

@AndroidEntryPoint
class ChatFragment : Fragment() {

    private val userViewModel: UserViewModel by activityViewModels()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?,
    ): View = FragmentChatBinding.inflate(inflater, container, false).root

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        requireActivity().addMenuProvider(object : MenuProvider {
            override fun onCreateMenu(menu: Menu, menuInflater: MenuInflater) {
                menuInflater.inflate(R.menu.chat_menu, menu)
            }

            override fun onMenuItemSelected(menuItem: MenuItem): Boolean {
                if (menuItem.itemId != R.id.sign_out) {
                    return false
                }
                userViewModel.signOut()
                return true
            }
        }, viewLifecycleOwner, Lifecycle.State.RESUMED)

        val navController = findNavController()
        userViewModel.user.observe(viewLifecycleOwner) { user ->
            if (user == null && navController.currentDestination?.id == R.id.chat_fragment) {
                navController.navigate(R.id.show_login_fragment)
            }
        }
    }
}
