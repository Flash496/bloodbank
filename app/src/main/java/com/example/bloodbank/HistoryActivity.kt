package com.example.bloodbank

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.bloodbank.adapter.HistoryAdapter
import com.example.bloodbank.databinding.ActivityHistoryBinding
import com.example.bloodbank.model.DonationRecord
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.Query

class HistoryActivity : AppCompatActivity() {

    private lateinit var binding: ActivityHistoryBinding
    private val db = FirebaseFirestore.getInstance()
    private val auth = FirebaseAuth.getInstance()
    private val historyList = mutableListOf<DonationRecord>()
    private lateinit var adapter: HistoryAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityHistoryBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setSupportActionBar(binding.historyToolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        binding.historyToolbar.setNavigationOnClickListener { finish() }

        setupRecyclerView()
        loadHistory()
    }

    private fun setupRecyclerView() {
        adapter = HistoryAdapter(historyList)
        binding.rvHistory.layoutManager = LinearLayoutManager(this)
        binding.rvHistory.adapter = adapter
    }

    private fun loadHistory() {
        val uid = auth.currentUser?.uid ?: return
        db.collection("donations")
            .whereEqualTo("donorId", uid)
            .orderBy("date", Query.Direction.DESCENDING)
            .get()
            .addOnSuccessListener { documents ->
                historyList.clear()
                for (doc in documents) {
                    val record = doc.toObject(DonationRecord::class.java)
                    historyList.add(record)
                }
                adapter.notifyDataSetChanged()
                updateBadge(historyList.size)
            }
    }

    private fun updateBadge(count: Int) {
        binding.tvDonationCount.text = "Total Donations: $count"
        val badge = when {
            count >= 10 -> "🏆 Level: Gold Hero"
            count >= 5 -> "🥈 Level: Silver Donor"
            count >= 1 -> "🥉 Level: Bronze LifeSaver"
            else -> "🎖️ Level: Rookie"
        }
        binding.tvCurrentBadge.text = badge
    }
}
