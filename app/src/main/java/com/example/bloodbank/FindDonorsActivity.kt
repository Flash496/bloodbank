package com.example.bloodbank

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.bloodbank.adapter.DonorAdapter
import com.example.bloodbank.databinding.ActivityFindDonorsBinding
import com.example.bloodbank.repository.BloodRepository

class FindDonorsActivity : AppCompatActivity() {

    private lateinit var binding: ActivityFindDonorsBinding
    private lateinit var adapter: DonorAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityFindDonorsBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupToolbar()
        setupRecyclerView()
        setupSearch()
    }

    private fun setupToolbar() {
        setSupportActionBar(binding.toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        binding.toolbar.setNavigationOnClickListener {
            onBackPressedDispatcher.onBackPressed()
        }
    }

    private fun setupRecyclerView() {
        adapter = DonorAdapter(BloodRepository.getDonors()) { donor ->
            val intent = Intent(Intent.ACTION_DIAL)
            intent.data = Uri.parse("tel:${donor.phone}")
            startActivity(intent)
        }
        binding.donorRecyclerView.layoutManager = LinearLayoutManager(this)
        binding.donorRecyclerView.adapter = adapter
    }

    private fun setupSearch() {
        binding.etSearch.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                val query = s.toString().trim()
                val filteredList = if (query.isEmpty()) {
                    BloodRepository.getDonors()
                } else {
                    BloodRepository.getDonors().filter { 
                        it.bloodGroup.contains(query, ignoreCase = true) || 
                        it.location.contains(query, ignoreCase = true)
                    }
                }
                adapter.updateList(filteredList)
            }
            override fun afterTextChanged(s: Editable?) {}
        })
    }
}
