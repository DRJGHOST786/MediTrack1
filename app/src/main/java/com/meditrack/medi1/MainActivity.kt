package com.meditrack.medi1

import android.content.Context
import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.meditrack.medi1.activities.LoginDairyActivity
import com.meditrack.medi1.activities.LoginFarmerActivity
import com.meditrack.medi1.activities.LoginManagerActivity
import com.meditrack.medi1.activities.LoginPharmacistActivity
import com.meditrack.medi1.activities.LoginVetActivity
import com.meditrack.medi1.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Set up click listeners for role buttons - navigate to login screens
        binding.farmerButton.setOnClickListener {
            startActivity(Intent(this, LoginFarmerActivity::class.java))
        }

        binding.vetButton.setOnClickListener {
            startActivity(Intent(this, LoginVetActivity::class.java))
        }

        binding.pharmacistButton.setOnClickListener {
            startActivity(Intent(this, LoginPharmacistActivity::class.java))
        }

        binding.farmManagerButton.setOnClickListener {
            startActivity(Intent(this, LoginManagerActivity::class.java))
        }

        binding.dairyManagementButton.setOnClickListener {
            startActivity(Intent(this, LoginDairyActivity::class.java))
        }


    }

    companion object {
        /**
         * Creates an intent for starting MainActivity
         */
        fun newIntent(context: Context): Intent {
            return Intent(context, MainActivity::class.java).apply {
                flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            }
        }
    }
}
