package com.example.a8137769assignment2.ui.dashboard

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.navigation.findNavController
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.a8137769assignment2.data.model.DashboardEntity
import com.example.a8137769assignment2.databinding.ItemDashboardBinding

class DashboardAdapter : ListAdapter<DashboardEntity, DashboardAdapter.DashboardViewHolder>(DiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): DashboardViewHolder {
        val binding = ItemDashboardBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return DashboardViewHolder(binding)
    }

    override fun onBindViewHolder(holder: DashboardViewHolder, position: Int) {
        val item = getItem(position)
        holder.bind(item)
    }

    inner class DashboardViewHolder(private val binding: ItemDashboardBinding) : RecyclerView.ViewHolder(binding.root) {
        fun bind(entity: DashboardEntity) {
            // Bind the correct data fields
            binding.tvName.text = entity.name
            binding.tvLocation.text = entity.location

            binding.root.setOnClickListener {
                // Navigate to Details, passing the full entity object
                val action = DashboardFragmentDirections.actionDashboardFragmentToDetailsFragment(entity)
                it.findNavController().navigate(action)
            }
        }
    }

    class DiffCallback : DiffUtil.ItemCallback<DashboardEntity>() {
        override fun areItemsTheSame(oldItem: DashboardEntity, newItem: DashboardEntity) =
            oldItem.name == newItem.name // Use a unique identifier
        override fun areContentsTheSame(oldItem: DashboardEntity, newItem: DashboardEntity) =
            oldItem == newItem
    }
}
