package com.example.myapplication



import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val recyclerView: RecyclerView = findViewById(R.id.recyclerView_emails)

        // 1. Tạo dữ liệu giả lập (mock data)
        val emailList = createMockEmails()

        // 2. Khởi tạo Adapter
        val adapter = EmailAdapter(emailList)

        // 3. Gán Adapter cho RecyclerView
        recyclerView.adapter = adapter

        // 4. Thiết lập Layout Manager (Không cần thiết nếu đã có trong XML)
        // recyclerView.layoutManager = LinearLayoutManager(this)

        // Lưu ý: Giao diện ví dụ có thanh tìm kiếm và menu Hamburger,
        // bạn sẽ cần thêm Toolbar/App Bar và các icon tương ứng để hoàn thiện.
    }

    private fun createMockEmails(): List<Email> {
        return listOf(
            Email(
                senderName = "Edurila.com",
                subject = "\$19 Only (First 10 spots) - Bestselling...",
                preview = "Are you looking to Learn Web Designing...",
                time = "12:34 PM",
                isStarred = true,
                isSelected = true // Giả lập mục đầu tiên đang được chọn
            ),
            Email(
                senderName = "Chris Abad",
                subject = "Help make Campaign Monitor better",
                preview = "Let us know your thoughts! No Images...",
                time = "11:22 AM",
                isStarred = false
            ),
            Email(
                senderName = "Tuto.com",
                subject = "8h de formation gratuite et les nouvea...",
                preview = "Photoshop, SEO, Blender, CSS, WordPre...",
                time = "11:04 AM",
                isStarred = false
            ),
            Email(
                senderName = "support",
                subject = "Société OVH : suivi de vos services - hp...",
                preview = "SAS OVH - http://www.ovh.com 2 rue K...",
                time = "10:26 AM",
                isStarred = true
            ),
            Email(
                senderName = "Matt from Ionic",
                subject = "The New Ionic Creator Is Here!",
                preview = "Announcing the all-new Creator, build...",
                time = "10:00 AM",
                isStarred = false
            )
        )
    }
}