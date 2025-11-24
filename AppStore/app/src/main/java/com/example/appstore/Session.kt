package com.example.appstore

data class Section(
    val title: String, // Ví dụ: "Sponsored • Suggested for you"
    val apps: List<App>, // Danh sách các ứng dụng trong mục này
    val isHorizontal: Boolean = true // Nếu là true thì dùng cuộn ngang
)