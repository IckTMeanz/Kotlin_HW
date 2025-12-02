package com.example.myapplication

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class StudentAdapter(
    private val list: MutableList<Student>,
    private val onClick: (Student, Int) -> Unit
) : RecyclerView.Adapter<StudentAdapter.VH>() {

    inner class VH(v: View) : RecyclerView.ViewHolder(v) {
        val tvMssv: TextView = v.findViewById(R.id.tvMSSV)
        val tvName: TextView = v.findViewById(R.id.tvName)

        init {
            v.setOnClickListener {
                onClick(list[adapterPosition], adapterPosition)
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_student, parent, false)
        return VH(view)
    }

    override fun getItemCount() = list.size

    override fun onBindViewHolder(holder: VH, position: Int) {
        val s = list[position]
        holder.tvMssv.text = s.mssv
        holder.tvName.text = s.name
    }
}
