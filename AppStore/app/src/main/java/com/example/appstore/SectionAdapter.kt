package com.example.appstore

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class SectionAdapter(private val sections: List<Section>) :
    RecyclerView.Adapter<SectionAdapter.SectionViewHolder>() {

    class SectionViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val title: TextView = itemView.findViewById(R.id.tv_section_title)
        val childRecyclerView: RecyclerView = itemView.findViewById(R.id.rv_child_apps)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): SectionViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.list_item_section, parent, false)
        return SectionViewHolder(view)
    }

    override fun onBindViewHolder(holder: SectionViewHolder, position: Int) {
        val section = sections[position]

        holder.title.text = section.title

        // 1. Cài đặt Layout Manager cho RecyclerView con
        val layoutManager = LinearLayoutManager(
            holder.childRecyclerView.context,
            LinearLayoutManager.HORIZONTAL, // Cuộn ngang
            false
        )
        holder.childRecyclerView.layoutManager = layoutManager

        // 2. Gán AppAdapter (Adapter con)
        holder.childRecyclerView.adapter = AppAdapter(section.apps)

        // Tối ưu hiệu suất cho Nested RecyclerView
        holder.childRecyclerView.setHasFixedSize(true)
        holder.childRecyclerView.isNestedScrollingEnabled = false
    }

    override fun getItemCount() = sections.size
}