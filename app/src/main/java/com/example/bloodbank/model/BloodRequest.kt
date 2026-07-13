package com.example.bloodbank.model

data class BloodRequest(
    val id: String = "",
    val patientName: String = "",
    val bloodGroup: String = "",
    val hospitalName: String = "",
    val urgency: String = "",
    val contactNumber: String = "",
    val latitude: Double = 0.0,
    val longitude: Double = 0.0,
    val requesterId: String = "",
    val timestamp: Long = System.currentTimeMillis()
)
