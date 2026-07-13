package com.example.bloodbank.model

data class DonationRecord(
    val id: String = "",
    val donorId: String = "",
    val hospitalId: String = "",
    val hospitalName: String = "",
    val date: Long = System.currentTimeMillis(),
    val bloodType: String = ""
)
