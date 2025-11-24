package com.example.myapplication

import android.util.TypedValue
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView

class EmailAdapter(private val emails: List<Email>) :
    RecyclerView.Adapter<EmailAdapter.EmailViewHolder>() {

    // 1. ViewHolder: Giữ tham chiếu đến các View trong mỗi item
    class EmailViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val initial: TextView = itemView.findViewById(R.id.tv_sender_initial)
        val senderName: TextView = itemView.findViewById(R.id.tv_sender_name)
        val subject: TextView = itemView.findViewById(R.id.tv_subject)
        val preview: TextView = itemView.findViewById(R.id.tv_preview)
        val time: TextView = itemView.findViewById(R.id.tv_time)
        val star: ImageView = itemView.findViewById(R.id.iv_star)
        val selectedIcon: ImageView = itemView.findViewById(R.id.iv_selected)
    }

    // 2. onCreateViewHolder: Tạo ViewHolder và gắn layout item
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): EmailViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.list_item_email, parent, false)
        return EmailViewHolder(view)
    }

    // 3. onBindViewHolder: Đổ dữ liệu từ Data Class vào View
    override fun onBindViewHolder(holder: EmailViewHolder, position: Int) {
        val email = emails[position]

        // Thiết lập dữ liệu cơ bản
        holder.initial.text = email.senderName.first().toString() // Chữ cái đầu
        holder.senderName.text = email.senderName
        holder.subject.text = email.subject
        holder.preview.text = email.preview
        holder.time.text = email.time

        // Xử lý Star/Đánh dấu
        val starDrawable = if (email.isStarred) R.drawable.star else R.drawable.star_border
        holder.star.setImageResource(starDrawable)

        // Xử lý trạng thái Selected/Được chọn (giả lập chế độ chọn)
        if (email.isSelected) {
            holder.selectedIcon.visibility = View.VISIBLE
            holder.initial.visibility = View.GONE
            // Thiết lập nền màu xám nhạt cho item được chọn
            holder.itemView.setBackgroundColor(ContextCompat.getColor(holder.itemView.context, R.color.selected_item_background))
        } else {
            holder.selectedIcon.visibility = View.GONE
            holder.initial.visibility = View.VISIBLE
            
            // Thiết lập nền mặc định (Hiệu ứng Ripple)
            // Sử dụng TypedValue để lấy resourceId của selectableItemBackground từ theme hiện tại
            val typedValue = TypedValue()
            holder.itemView.context.theme.resolveAttribute(
                android.R.attr.selectableItemBackground,
                typedValue,
                true
            )
            holder.itemView.setBackgroundResource(typedValue.resourceId)
        }

        // Cập nhật màu nền cho Initial
        val colorResId = getColorForInitial(email.senderName.first())
        (holder.initial.background.mutate() as? android.graphics.drawable.ShapeDrawable)?.paint?.color =
            ContextCompat.getColor(holder.itemView.context, colorResId)
    }

    // 4. getItemCount: Trả về số lượng item trong danh sách
    override fun getItemCount() = emails.size

    // Hàm hỗ trợ để tạo màu sắc ngẫu nhiên/nhất quán cho chữ cái đầu
    private fun getColorForInitial(initial: Char): Int {
        val colors = arrayOf(
            R.color.color_A, R.color.color_B, R.color.color_C, R.color.color_D,
            R.color.color_E, R.color.color_F
        )
        // Dùng mã ASCII của chữ cái để chọn màu nhất quán
        // Sử dụng uppercaseChar() thay vì toUpperCase() (đã deprecated)
        val index = initial.uppercaseChar().code % colors.size
        return colors[index]
    }
}