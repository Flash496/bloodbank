package com.example.bloodbank.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.bloodbank.databinding.ItemDonorBinding
import com.example.bloodbank.model.Donor

class DonorAdapter(
    private var donors: List<Donor>,
    private val onItemClick: (Donor) -> Unit
) : RecyclerView.Adapter<DonorAdapter.ViewHolder>() {

    inner class ViewHolder(private val binding: ItemDonorBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(donor: Donor) {
            binding.tvBloodGroup.text = donor.bloodGroup
            binding.tvDonorName.text = donor.name
            binding.tvLocation.text = donor.location
            binding.tvPhone.text = "Phone: " + donor.phone

            binding.root.setOnClickListener { onItemClick(donor) }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemDonorBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.bind(donors[position])
    }

    override fun getItemCount(): Int = donors.size

    fun updateList(newList: List<Donor>) {
        donors = newList
        notifyDataSetChanged()
    }
}
