package com.invoiceorganizer

import android.os.Bundle
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.navigation.findNavController
import androidx.navigation.ui.AppBarConfiguration
import androidx.navigation.ui.NavigationUI
import com.invoiceorganizer.databinding.ActivityMainBinding
import com.invoiceorganizer.presentation.viewmodel.MainViewModel
import dagger.hilt.android.AndroidEntryPoint

/**
 * Main Activity with bottom navigation.
 */
@AndroidEntryPoint
class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private val viewModel: MainViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupNavigation()
        setupViewModel()
    }

    private fun setupNavigation() {
        val navController = findNavController(R.id.navHostFragment)

        // Setup bottom navigation
        binding.bottomNav.setupWithNavController(navController)

        // Handle navigation between main destinations
        navController.addOnDestinationChangedListener { _, destination, _ ->
            when (destination.id) {
                R.id.cameraFragment -> {
                    binding.bottomNav.visibility = android.view.View.VISIBLE
                }
                R.id.previewFragment -> {
                    binding.bottomNav.visibility = android.view.View.GONE
                }
                R.id.invoicesFragment -> {
                    binding.bottomNav.visibility = android.view.View.VISIBLE
                }
                R.id.searchFragment -> {
                    binding.bottomNav.visibility = android.view.View.VISIBLE
                }
                R.id.statisticsFragment -> {
                    binding.bottomNav.visibility = android.view.View.VISIBLE
                }
            }
        }
    }

    private fun setupViewModel() {
        // Observe any main-level state if needed
    }

    override fun onSupportNavigateUp(): Boolean {
        val navController = findNavController(R.id.navHostFragment)
        return NavigationUI.navigateUp(navController) || super.onSupportNavigateUp()
    }
}
