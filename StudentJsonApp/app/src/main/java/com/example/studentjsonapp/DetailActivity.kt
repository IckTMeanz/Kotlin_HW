
package com.example.studentjson

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.bumptech.glide.Glide
import kotlinx.android.synthetic.main.activity_detail.*

class DetailActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detail)

        val s = intent.getSerializableExtra("student") as Student

        tvName.text = s.hoten
        tvMssv.text = s.mssv
        tvBirth.text = s.ngaysinh
        tvEmail.text = s.email

        Glide.with(this).load(s.thumbnail).into(imgAvatar)
    }
}
