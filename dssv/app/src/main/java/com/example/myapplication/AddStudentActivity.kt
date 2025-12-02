package com.example.myapplication

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity

class AddStudentActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_student)

        val btn = findViewById<Button>(R.id.btnAdd)

        btn.setOnClickListener {

            val s = Student(
                findViewById<EditText>(R.id.edtMSSV).text.toString(),
                findViewById<EditText>(R.id.edtName).text.toString(),
                findViewById<EditText>(R.id.edtPhone).text.toString(),
                findViewById<EditText>(R.id.edtAddress).text.toString()
            )

            MainActivity.studentList.add(s)
            finish()
        }
    }
}
