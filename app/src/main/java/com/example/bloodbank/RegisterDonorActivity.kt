package com.example.bloodbank

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.bloodbank.databinding.ActivityRegisterDonorBinding

import com.example.bloodbank.model.Donor
import com.example.bloodbank.repository.BloodRepository

class RegisterDonorActivity : AppCompatActivity() {

    private lateinit var binding: ActivityRegisterDonorBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityRegisterDonorBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupToolbar()
        setupBloodGroupSpinner()
        setupRegisterButton()
    }

    private fun setupToolbar() {
        setSupportActionBar(binding.toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        binding.toolbar.setNavigationOnClickListener {
            onBackPressedDispatcher.onBackPressed()
        }
    }

    private fun setupBloodGroupSpinner() {
        val bloodGroups = arrayOf("A+", "A-", "B+", "B-", "O+", "O-", "AB+", "AB-")
        val adapter = ArrayAdapter(this, android.R.layout.simple_dropdown_item_1line, bloodGroups)
        binding.autoCompleteBloodGroup.setAdapter(adapter)
    }

    private fun setupRegisterButton() {
        binding.btnRegister.setOnClickListener {
            val name = binding.etFullName.text.toString()
            val bloodGroup = binding.autoCompleteBloodGroup.text.toString()
            val phone = binding.etPhone.text.toString()
            val location = binding.etLocation.text.toString()

            if (name.isEmpty() || bloodGroup.isEmpty() || phone.isEmpty() || location.isEmpty()) {
                Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val newDonor = Donor(
                id = System.currentTimeMillis().toString(),
                name = name,
                bloodGroup = bloodGroup,
                location = location,
                phone = phone
            )

            BloodRepository.addDonor(newDonor)
            Toast.makeText(this, "Thank you, $name! You are now registered as a donor.", Toast.LENGTH_LONG).show()
            finish()
        }
    }
}
