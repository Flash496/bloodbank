package com.example.bloodbank.model

data class DonationCamp(
    val id: String = "",
    val name: String = "",
    val locationName: String = "",
    val latitude: Double = 0.0,
    val longitude: Double = 0.0,
    val date: String = "",
    val time: String = "",
    val contactPerson: String = "",
    val timestamp: Long = System.currentTimeMillis()
)
