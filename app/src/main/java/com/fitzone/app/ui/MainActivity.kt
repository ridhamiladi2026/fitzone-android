package com.fitzone.app.ui

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import com.fitzone.app.R
import com.fitzone.app.databinding.ActivityMainBinding

// Écran principal : la barre de navigation en bas + un Fragment par onglet
class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)


        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)


        if (savedInstanceState == null) {
            showFragment(HomeFragment())
        }

        // B : chaque onglet de la barre affiche son Fragment
        binding.bottomNav.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_home -> showFragment(HomeFragment())
                R.id.nav_workouts -> showFragment(WorkoutsFragment())
                R.id.nav_progress -> showFragment(ProgressFragment())
                R.id.nav_schedule -> showFragment(ScheduleFragment())
                R.id.nav_profile -> showFragment(ProfileFragment())
            }
            true
        }
    }

    // C : remplace le Fragment affiché
    private fun showFragment(fragment: Fragment) {
        supportFragmentManager.beginTransaction()
            .replace(R.id.fragmentContainer, fragment)
            .commit()
    }


    fun openTab(tabId: Int) {
        binding.bottomNav.selectedItemId = tabId
    }
}
