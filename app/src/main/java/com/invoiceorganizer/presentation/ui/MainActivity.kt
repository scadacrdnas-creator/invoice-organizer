package com.invoiceorganizer.presentation.ui

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.navigation.NavController
import androidx.navigation.fragment.NavHostFragment
import androidx.navigation.ui.AppBarConfiguration
import androidx.navigation.ui.setupWithNavController
import com.google.android.material.bottomnavigation.BottomNavigationView
import com.invoiceorganizer.R

/**
 * Main activity with bottom navigation.
 */
class MainActivity : AppCompatActivity() {

    private lateinit var navController: NavController

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        setupNavigation()
    }

    /**
     * Setup navigation between fragments.
     */
    private fun setupNavigation() {
        val navHostFragment = supportFragmentManager
            .findFragmentById(R.id.nav_host_fragment) as NavHostFragment
        navController = navHostFragment.navController

        val bottomNavigation: BottomNavigationView = findViewById(R.id.bottom_navigation)
        
        // Setup bottom navigation with NavController
        bottomNavigation.setupWithNavController(navController)

        // Hide bottom navigation for certain destinations
        navController.addOnDestinationChangedListener { controller, destination, _ ->
            when (destination.id) {
                R.id.cameraFragment -> {
                    bottomNavigation.visibility = GONE
                }
                R.id.invoicePreviewFragment -> {
                    bottomNavigation.visibility = GONE
                }
                R.id.batchReviewFragment -> {
                    bottomNavigation.visibility = GONE
                }
                else -> {
                    bottomNavigation.visibility = VISIBLE
                }
            }
        }
    }
}
