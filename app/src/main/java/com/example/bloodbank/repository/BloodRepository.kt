package com.example.bloodbank.repository

import com.example.bloodbank.model.BloodRequest
import com.example.bloodbank.model.Donor

object BloodRepository {
    private val requests = mutableListOf<BloodRequest>(
        BloodRequest("1", "John Doe", "A+", "City General Hospital", "URGENT", "+1 (555) 019-2834"),
        BloodRequest("2", "Alice Smith", "O-", "St. Jude Medical Center", "URGENT", "+1 (555) 014-9988"),
        BloodRequest("3", "Robert Johnson", "B+", "Grace Memorial Hospital", "NORMAL", "+1 (555) 017-4422"),
        BloodRequest("4", "Emily Davis", "AB-", "Metro Health Clinic", "NORMAL", "+1 (555) 012-3344")
    )

    private val donors = mutableListOf<Donor>(
        Donor("1", "Michael Scott", "O+", "Scranton", "570-555-1212"),
        Donor("2", "Jim Halpert", "A-", "Scranton", "570-555-1213"),
        Donor("3", "Pam Beesly", "AB+", "Scranton", "570-555-1214")
    )

    fun getRequests(): List<BloodRequest> = requests

    fun addRequest(request: BloodRequest) {
        requests.add(0, request)
    }

    fun getDonors(): List<Donor> = donors

    fun addDonor(donor: Donor) {
        donors.add(donor)
    }
}
