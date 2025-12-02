package com.example.myapplication

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity

class DetailActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detail)

        val student = intent.getSerializableExtra("student") as Student
        val pos = intent.getIntExtra("position", -1)

        val edtMssv = findViewById<EditText>(R.id.edtMSSV)
        val edtName = findViewById<EditText>(R.id.edtName)
        val edtPhone = findViewById<EditText>(R.id.edtPhone)
        val edtAddress = findViewById<EditText>(R.id.edtAddress)

        edtMssv.setText(student.mssv)
        edtName.setText(student.name)
        edtPhone.setText(student.phone)
        edtAddress.setText(student.address)

        findViewById<Button>(R.id.btnUpdate).setOnClickListener {

            MainActivity.studentList[pos].mssv = edtMssv.text.toString()
            MainActivity.studentList[pos].name = edtName.text.toString()
            MainActivity.studentList[pos].phone = edtPhone.text.toString()
            MainActivity.studentList[pos].address = edtAddress.text.toString()

            finish()
        }
    }
}
