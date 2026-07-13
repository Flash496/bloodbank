package com.example.bloodbank

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.bloodbank.databinding.ActivityRequestBloodBinding
import com.example.bloodbank.model.BloodRequest
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore

class RequestBloodActivity : AppCompatActivity() {

    private lateinit var binding: ActivityRequestBloodBinding
    private val db = FirebaseFirestore.getInstance()
    private val auth = FirebaseAuth.getInstance()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityRequestBloodBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupToolbar()
        setupDropdowns()
        setupSubmitButton()
    }

    private fun setupToolbar() {
        setSupportActionBar(binding.toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        binding.toolbar.setNavigationOnClickListener {
            onBackPressedDispatcher.onBackPressed()
        }
    }

    private fun setupDropdowns() {
        val bloodGroups = arrayOf("A+", "A-", "B+", "B-", "O+", "O-", "AB+", "AB-")
        val bloodAdapter = ArrayAdapter(this, android.R.layout.simple_dropdown_item_1line, bloodGroups)
        binding.autoCompleteBloodGroup.setAdapter(bloodAdapter)

        val urgencies = arrayOf("NORMAL", "URGENT", "CRITICAL")
        val urgencyAdapter = ArrayAdapter(this, android.R.layout.simple_dropdown_item_1line, urgencies)
        binding.autoCompleteUrgency.setAdapter(urgencyAdapter)
    }

    private fun setupSubmitButton() {
        binding.btnSubmitRequest.setOnClickListener {
            val patientName = binding.etPatientName.text.toString()
            val bloodGroup = binding.autoCompleteBloodGroup.text.toString()
            val hospital = binding.etHospital.text.toString()
            val urgency = binding.autoCompleteUrgency.text.toString()
            val contact = binding.etContact.text.toString()
            val uid = auth.currentUser?.uid ?: ""

            if (patientName.isEmpty() || bloodGroup.isEmpty() || hospital.isEmpty() || urgency.isEmpty() || contact.isEmpty()) {
                Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val requestId = db.collection("requests").document().id
            val newRequest = BloodRequest(
                id = requestId,
                patientName = patientName,
                bloodGroup = bloodGroup,
                hospitalName = hospital,
                urgency = urgency,
                contactNumber = contact,
                requesterId = uid,
                // In a real app, we would use a map picker for lat/lng
                latitude = 0.0, 
                longitude = 0.0
            )

            db.collection("requests").document(requestId).set(newRequest)
                .addOnSuccessListener {
                    Toast.makeText(this, "Blood request posted to cloud!", Toast.LENGTH_SHORT).show()
                    finish()
                }
                .addOnFailureListener {
                    Toast.makeText(this, "Failed to post request", Toast.LENGTH_SHORT).show()
                }
        }
    }
}
