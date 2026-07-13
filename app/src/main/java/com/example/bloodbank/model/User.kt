package com.example.bloodbank.model

enum class UserRole {
    INDIVIDUAL,
    HOSPITAL
}

data class User(
    val uid: String = "",
    val name: String = "",
    val email: String = "",
    val role: UserRole = UserRole.INDIVIDUAL,
    val bloodType: String? = null,
    val location: UserLocation? = null,
    val phoneNumber: String = ""
)

data class UserLocation(
    val latitude: Double = 0.0,
    val longitude: Double = 0.0,
    val address: String = ""
)
