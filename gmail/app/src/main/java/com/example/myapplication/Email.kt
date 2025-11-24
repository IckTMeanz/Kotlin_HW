package com.example.myapplication

data class Email(
    val senderName: String,
    val subject: String,
    val preview: String,
    val time: String,
    val isStarred: Boolean,
    val isSelected: Boolean = false // Dùng cho chế độ chọn
)