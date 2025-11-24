package com.example.appstore

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // 1. Tạo dữ liệu giả lập
        val sections = createMockSections()

        // 2. Thiết lập Parent RecyclerView (Cuộn dọc)
        val mainRecyclerView: RecyclerView = findViewById(R.id.main_recycler_view)

        mainRecyclerView.layoutManager = LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false)

        // 3. Gán SectionAdapter
        mainRecyclerView.adapter = SectionAdapter(sections)
    }

    private fun createMockSections(): List<Section> {
        // Dữ liệu giả lập cho mục 1: Suggested for you (Cần icon)
        val suggestedApps = listOf(
            App("Mech Assemble: Zombie Swarm", "Action", 4.8, "624 MB", R.drawable.ic_app_skull),
            App("MU: Hồng Hoả Đao", "Role Playing", 4.8, "339 MB", R.drawable.ic_app_mu),
            App("War Inc: Rising", "Strategy", 4.9, "231 MB", R.drawable.ic_app_war)
        )

        // Dữ liệu giả lập cho mục 2: Recommended for you (Cần icon)
        val recommendedApps = listOf(
            App("Suno - AI Music &", "Games", 4.7, "50 MB", R.drawable.ic_app_suno),
            App("Claude by", "Apps", 4.6, "12 MB", R.drawable.ic_app_claude),
            App("DramaBox -", "Search", 4.5, "88 MB", R.drawable.ic_app_drama),
            App("Pike Games", "Books", 4.4, "90 MB", R.drawable.ic_app_war)
        )

        // Tạo các Section
        return listOf(
            Section("Sponsored • Suggested for you", suggestedApps),
            Section("Recommended for you", recommendedApps)
            // Thêm nhiều section khác nếu cần
        )
    }
}