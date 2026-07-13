package com.example.bloodbank

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.bloodbank.adapter.BloodRequestAdapter
import com.example.bloodbank.databinding.ActivityMainBinding
import com.example.bloodbank.model.BloodRequest
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.Query

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var adapter: BloodRequestAdapter
    private val db = FirebaseFirestore.getInstance()
    private val auth = FirebaseAuth.getInstance()
    private val requestList = mutableListOf<BloodRequest>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupRecyclerView()
        setupListeners()
        listenForRequests()
    }

    private fun setupRecyclerView() {
        adapter = BloodRequestAdapter(requestList) { request ->
            val intent = Intent(Intent.ACTION_DIAL)
            intent.data = Uri.parse("tel:${request.contactNumber}")
            startActivity(intent)
        }
        binding.requestsRecyclerView.layoutManager = LinearLayoutManager(this)
        binding.requestsRecyclerView.adapter = adapter
    }

    private fun listenForRequests() {
        db.collection("requests")
            .orderBy("timestamp", Query.Direction.DESCENDING)
            .addSnapshotListener { value, error ->
                if (error != null) {
                    return@addSnapshotListener
                }
                if (value != null) {
                    requestList.clear()
                    for (doc in value.documents) {
                        val request = doc.toObject(BloodRequest::class.java)
                        if (request != null) {
                            requestList.add(request)
                        }
                    }
                    adapter.notifyDataSetChanged()
                }
            }
    }

    private fun setupListeners() {
        binding.btnRegisterDonor.setOnClickListener {
            startActivity(Intent(this, RegisterDonorActivity::class.java))
        }

        binding.btnFindDonors.setOnClickListener {
            startActivity(Intent(this, MapsActivity::class.java))
        }

        binding.btnRequestBlood.setOnClickListener {
            startActivity(Intent(this, RequestBloodActivity::class.java))
        }

        binding.btnHistory.setOnClickListener {
            startActivity(Intent(this, HistoryActivity::class.java))
        }

        binding.btnHealthQuiz.setOnClickListener {
            startActivity(Intent(this, HealthQuizActivity::class.java))
        }
        
        binding.ivProfile.setOnClickListener {
            auth.signOut()
            startActivity(Intent(this, LoginActivity::class.java))
            finish()
        }
    }
}
