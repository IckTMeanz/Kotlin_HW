
package com.example.studentjson

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import kotlinx.coroutines.*
import org.json.JSONArray
import java.net.URL
import androidx.recyclerview.widget.RecyclerView
import android.widget.SearchView

class MainActivity : AppCompatActivity() {

    private val students = mutableListOf<Student>()
    private lateinit var adapter: StudentAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val recycler = findViewById<RecyclerView>(R.id.recyclerView)
        val search = findViewById<SearchView>(R.id.searchView)

        adapter = StudentAdapter(students) {
            val i = Intent(this, DetailActivity::class.java)
            i.putExtra("student", it)
            startActivity(i)
        }

        recycler.layoutManager = LinearLayoutManager(this)
        recycler.adapter = adapter

        loadData()

        search.setOnQueryTextListener(object : SearchView.OnQueryTextListener {
            override fun onQueryTextSubmit(query: String?) = false
            override fun onQueryTextChange(newText: String?): Boolean {
                adapter.filter.filter(newText)
                return true
            }
        })
    }

    private fun loadData() {
        CoroutineScope(Dispatchers.IO).launch {
            val json = URL("https://lebavui.io.vn/students").readText()
            val arr = JSONArray(json)
            for (i in 0 until arr.length()) {
                val o = arr.getJSONObject(i)
                students.add(
                    Student(
                        o.getString("hoten"),
                        o.getString("mssv"),
                        o.getString("ngaysinh"),
                        o.getString("email"),
                        o.getString("thumbnail")
                    )
                )
            }
            withContext(Dispatchers.Main) {
                adapter.setData(students)
            }
        }
    }
}
