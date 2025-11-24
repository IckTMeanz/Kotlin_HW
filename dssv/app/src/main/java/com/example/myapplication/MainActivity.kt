package com.example.myapplication
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {

    private lateinit var edtId: EditText
    private lateinit var edtName: EditText
    private lateinit var btnAdd: Button
    private lateinit var btnUpdate: Button
    private lateinit var rcvStudents: RecyclerView

    private val students = mutableListOf<Student>()
    private lateinit var adapter: StudentAdapter
    private var selectedIndex = -1

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        edtId = findViewById(R.id.edtId)
        edtName = findViewById(R.id.edtName)
        btnAdd = findViewById(R.id.btnAdd)
        btnUpdate = findViewById(R.id.btnUpdate)
        rcvStudents = findViewById(R.id.rcvStudents)

        adapter = StudentAdapter(students, object : StudentAdapter.OnItemClick {
            override fun onItemClick(student: Student, position: Int) {
                selectedIndex = position
                edtId.setText(student.id)
                edtName.setText(student.name)
            }

            override fun onDeleteClick(position: Int) {
                students.removeAt(position)
                adapter.notifyItemRemoved(position)
            }
        })

        rcvStudents.layoutManager = LinearLayoutManager(this)
        rcvStudents.adapter = adapter

        btnAdd.setOnClickListener {
            val id = edtId.text.toString()
            val name = edtName.text.toString()

            students.add(Student(id, name))
            adapter.notifyItemInserted(students.size - 1)

            edtId.setText("")
            edtName.setText("")
        }

        btnUpdate.setOnClickListener {
            if (selectedIndex != -1) {
                students[selectedIndex].id = edtId.text.toString()
                students[selectedIndex].name = edtName.text.toString()
                adapter.notifyItemChanged(selectedIndex)
            }
        }
    }
}
