package com.example.mydosug

import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowCompat
import androidx.core.view.isVisible
import androidx.navigation.fragment.NavHostFragment
import androidx.navigation.ui.setupWithNavController
import com.google.android.material.bottomnavigation.BottomNavigationView

class  MainActivity : AppCompatActivity(), NavbarHider{

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        setupNavigationListener()
    }

    private fun setupNavigationListener() {
        val bottomNav = findViewById<BottomNavigationView>(R.id.navigation)
        val navHostFragment =
            supportFragmentManager.findFragmentById(R.id.nav_host_fragment) as NavHostFragment
        val navController = navHostFragment.navController
        findViewById<BottomNavigationView>(R.id.navigation).setupWithNavController(navController)


        bottomNav.setOnItemReselectedListener { item ->
            navController.popBackStack(item.itemId, inclusive = true)
            navController.navigate(item.itemId)
        }

        navController.addOnDestinationChangedListener { _, destination, _ ->
            when (destination.id) {

                R.id.authorizationFragment -> {
                    transparentStatusBar()
                    bottomNav.isVisible = false
                }

                R.id.registrationFragment -> {
                    transparentStatusBar()
                    bottomNav.isVisible = false
                }

                R.id.enterNameFragment ->{
                    transparentStatusBar()
                    bottomNav.isVisible = false
                }
                R.id.enterCityFragment ->{
                    transparentStatusBar()
                    bottomNav.isVisible = false
                }
                R.id.enterGenderFragment->{
                    transparentStatusBar()
                    bottomNav.isVisible = false
                }
                R.id.enterBirthDateFragment->{
                    transparentStatusBar()
                    bottomNav.isVisible = false
                }

                R.id.profileFragment -> {
                    transparentStatusBar()
                    bottomNav.isVisible = true
                }

            }



        }
    }

    private fun transparentStatusBar(){
        WindowCompat.setDecorFitsSystemWindows(window, false)
        window.statusBarColor = android.graphics.Color.TRANSPARENT

        val rootView = findViewById<View>(android.R.id.content)
        ViewCompat.setOnApplyWindowInsetsListener(rootView) { view, insets ->
            view.setPadding(0, 0, 0, 0)
            insets
        }
    }

}

interface NavbarHider{

}