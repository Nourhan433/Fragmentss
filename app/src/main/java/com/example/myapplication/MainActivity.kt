package com.example.myapplication

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.fragment.app.Fragment
import com.google.android.material.bottomnavigation.BottomNavigationView

class MainActivity : AppCompatActivity() {
    private lateinit var bottomnavigationview: BottomNavigationView
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_main)
        bottomnavigationview=findViewById(R.id.bottom_navigation)
        replaceFragment(HomeFragment())
        bottomnavigationview.setOnItemSelectedListener { item ->
            when(item.itemId){
                R.id.navigation_home ->replaceFragment(HomeFragment())
                R.id.navigation_setting ->replaceFragment(SettingFragment())



            }
            true

        }


        }

    private fun replaceFragment(fragment: Fragment) {
        supportFragmentManager.beginTransaction().replace(R.id.fragment_container,fragment)
            .commit()
    }
}
