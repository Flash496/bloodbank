package com.example.bloodbank

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.bloodbank.databinding.ActivityHospitalDashboardBinding

class HospitalDashboardActivity : AppCompatActivity() {

    private lateinit var binding: ActivityHospitalDashboardBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityHospitalDashboardBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnCreateRequest.setOnClickListener {
            startActivity(Intent(this, RequestBloodActivity::class.java))
        }

        binding.btnMessages.setOnClickListener {
            startActivity(Intent(this, ChatListActivity::class.java))
        }
    }
}
