package com.example.bloodbank

import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import com.example.bloodbank.databinding.ActivityHealthQuizBinding

class HealthQuizActivity : AppCompatActivity() {

    private lateinit var binding: ActivityHealthQuizBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityHealthQuizBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnCheckEligibility.setOnClickListener {
            checkEligibility()
        }
    }

    private fun checkEligibility() {
        val isEligible = binding.cbAge.isChecked &&
                binding.cbWeight.isChecked &&
                binding.cbHealth.isChecked &&
                binding.cbSurgery.isChecked &&
                binding.cbTattoo.isChecked

        binding.tvResult.visibility = View.VISIBLE
        if (isEligible) {
            binding.tvResult.text = "✅ You are eligible to donate! Find a nearby hospital or camp on the map."
            binding.tvResult.setTextColor(resources.getColor(R.color.urgency_normal, null))
        } else {
            binding.tvResult.text = "❌ Unfortunately, you may not be eligible to donate at this time. Please consult a doctor."
            binding.tvResult.setTextColor(resources.getColor(R.color.urgency_critical, null))
        }
    }
}
