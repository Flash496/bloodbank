package com.example.bloodbank.adapter

import android.content.res.ColorStateList
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import android.content.Intent
import com.example.bloodbank.R
import com.example.bloodbank.ChatActivity
import com.example.bloodbank.databinding.ItemBloodRequestBinding
import com.example.bloodbank.model.BloodRequest

class BloodRequestAdapter(
    private val requests: List<BloodRequest>,
    private val onItemClick: (BloodRequest) -> Unit
) : RecyclerView.Adapter<BloodRequestAdapter.ViewHolder>() {

    inner class ViewHolder(private val binding: ItemBloodRequestBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(request: BloodRequest) {
            binding.tvBloodGroup.text = request.bloodGroup
            binding.tvPatientName.text = request.patientName
            binding.tvHospital.text = request.hospitalName
            binding.tvUrgency.text = request.urgency
            binding.tvContact.text = "Contact: " + request.contactNumber

            val context = binding.root.context
            
            // ... (keep urgency color logic)
            val urgencyColor = when (request.urgency.uppercase()) {
                "CRITICAL" -> ContextCompat.getColor(context, R.color.urgency_critical)
                "URGENT" -> ContextCompat.getColor(context, R.color.urgency_urgent)
                else -> ContextCompat.getColor(context, R.color.urgency_normal)
            }
            binding.tvUrgency.backgroundTintList = ColorStateList.valueOf(urgencyColor)

            binding.root.setOnClickListener { onItemClick(request) }
            
            binding.ivChat.setOnClickListener {
                val intent = Intent(context, ChatActivity::class.java).apply {
                    putExtra("receiverId", request.requesterId)
                    putExtra("receiverName", request.hospitalName)
                }
                context.startActivity(intent)
            }

            binding.ivShare.setOnClickListener {
                val shareText = "BLOOD NEEDED!\nGroup: ${request.bloodGroup}\nPatient: ${request.patientName}\nHospital: ${request.hospitalName}\nUrgency: ${request.urgency}\nContact: ${request.contactNumber}"
                val intent = Intent(Intent.ACTION_SEND).apply {
                    type = "text/plain"
                    putExtra(Intent.EXTRA_TEXT, shareText)
                }
                context.startActivity(Intent.createChooser(intent, "Share Blood Request"))
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemBloodRequestBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.bind(requests[position])
    }

    override fun getItemCount(): Int = requests.size
}
