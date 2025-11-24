package com.example.appstore


data class App(
    val title: String,
    val category: String, // Ví dụ: Role Playing, Strategy
    val rating: Double,
    val size: String, // Ví dụ: 624 MB, 339 MB
    val iconResId: Int // ID tài nguyên Drawable cho icon
)