package edu.cnm.deepdive.chat.client

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.updatePadding
import androidx.lifecycle.ViewModelProvider
import com.google.android.material.snackbar.Snackbar
import dagger.hilt.android.AndroidEntryPoint
import edu.cnm.deepdive.chat.client.databinding.ActivityMainBinding
import edu.cnm.deepdive.chat.client.viewmodel.UserViewModel

@AndroidEntryPoint
class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val binding = ActivityMainBinding.inflate(layoutInflater)
        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { view, insets ->
            val safeArea = insets.getInsets(
                WindowInsetsCompat.Type.systemBars() or WindowInsetsCompat.Type.displayCutout(),
            )
            view.updatePadding(safeArea.left, safeArea.top, safeArea.right, safeArea.bottom)
            insets
        }
        setContentView(binding.root)
        setSupportActionBar(binding.toolbar)

        val userViewModel = ViewModelProvider(this)[UserViewModel::class.java]
        userViewModel.throwable.observe(this) { failure ->
            if (failure != null) {
                Snackbar.make(binding.root, R.string.authentication_failure, Snackbar.LENGTH_LONG)
                    .show()
            }
        }
    }
}
