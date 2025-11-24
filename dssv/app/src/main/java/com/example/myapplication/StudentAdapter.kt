package com.example.myapplication

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class StudentAdapter(
    private val list: MutableList<Student>,
    private val listener: OnItemClick
) : RecyclerView.Adapter<StudentAdapter.ViewHolder>() {

    interface OnItemClick {
        fun onItemClick(student: Student, position: Int)
        fun onDeleteClick(position: Int)
    }

    inner class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val tvName: TextView = view.findViewById(R.id.tvName)
        val tvId: TextView = view.findViewById(R.id.tvId)
        val btnDelete: ImageView = view.findViewById(R.id.btnDelete)

        init {
            view.setOnClickListener {
                listener.onItemClick(list[adapterPosition], adapterPosition)
            }
            btnDelete.setOnClickListener {
                listener.onDeleteClick(adapterPosition)
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_student, parent, false)
        return ViewHolder(view)
    }

    override fun getItemCount(): Int = list.size

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val s = list[position]
        holder.tvName.text = s.name
        holder.tvId.text = s.id
    }
}
