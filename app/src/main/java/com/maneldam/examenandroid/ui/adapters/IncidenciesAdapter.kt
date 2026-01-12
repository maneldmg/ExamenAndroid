package com.maneldam.examenandroid.ui.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.maneldam.examenandroid.databinding.IncidenciesLlistatBinding
import com.maneldam.examenandroid.models.IncidenciesEntity

class IncidenciesAdapter (private var items: List<IncidenciesEntity>): RecyclerView.Adapter<IncidenciesAdapter.ViewHolder>(){


    class ViewHolder(val binding: IncidenciesLlistatBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = IncidenciesLlistatBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.binding.incidents = items[position]
        holder.binding.executePendingBindings()
    }

    override fun getItemCount(): Int = items.size

    fun updateData(newItems: List<IncidenciesEntity>) {
        items = newItems
        notifyDataSetChanged()
    }

}