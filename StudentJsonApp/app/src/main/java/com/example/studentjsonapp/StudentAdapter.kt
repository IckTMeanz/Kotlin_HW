
package com.example.studentjson

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Filter
import android.widget.Filterable
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import java.util.*

class StudentAdapter(
    private val data: MutableList<Student>,
    private val onClick: (Student) -> Unit
) : RecyclerView.Adapter<StudentAdapter.VH>(), Filterable {

    private var filtered = data.toMutableList()

    fun setData(newData: List<Student>) {
        filtered = newData.toMutableList()
        notifyDataSetChanged()
    }

    class VH(v: View) : RecyclerView.ViewHolder(v) {
        val img: ImageView = v.findViewById(R.id.imgAvatar)
        val name: TextView = v.findViewById(R.id.tvName)
        val mssv: TextView = v.findViewById(R.id.tvMssv)
    }

    override fun onCreateViewHolder(p: ViewGroup, v: Int): VH {
        return VH(LayoutInflater.from(p.context).inflate(R.layout.item_student, p, false))
    }

    override fun onBindViewHolder(h: VH, i: Int) {
        val s = filtered[i]
        h.name.text = s.hoten
        h.mssv.text = s.mssv
        Glide.with(h.img.context).load(s.thumbnail).into(h.img)
        h.itemView.setOnClickListener { onClick(s) }
    }

    override fun getItemCount() = filtered.size

    override fun getFilter(): Filter = object : Filter() {
        override fun performFiltering(cs: CharSequence?): FilterResults {
            val q = cs.toString().lowercase(Locale.getDefault())
            val res = if (q.isEmpty()) data else data.filter {
                it.hoten.lowercase().contains(q) || it.mssv.lowercase().contains(q)
            }
            return FilterResults().apply { values = res }
        }

        override fun publishResults(cs: CharSequence?, fr: FilterResults?) {
            filtered = (fr?.values as List<Student>).toMutableList()
            notifyDataSetChanged()
        }
    }
}
