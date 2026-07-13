package com.example.bloodbank.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.bloodbank.R
import com.example.bloodbank.model.DonationRecord
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class HistoryAdapter(private val history: List<DonationRecord>) :
    RecyclerView.Adapter<HistoryAdapter.ViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_history, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val record = history[position]
        holder.hospitalName.text = record.hospitalName
        holder.bloodType.text = "Blood Type: ${record.bloodType}"
        
        val sdf = SimpleDateFormat("dd MMM yyyy", Locale.getDefault())
        holder.date.text = "Date: ${sdf.format(Date(record.date))}"
    }

    override fun getItemCount(): Int = history.size

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val hospitalName: TextView = view.findViewById(R.id.tvHospitalName)
        val date: TextView = view.findViewById(R.id.tvDonationDate)
        val bloodType: TextView = view.findViewById(R.id.tvBloodType)
    }
}
