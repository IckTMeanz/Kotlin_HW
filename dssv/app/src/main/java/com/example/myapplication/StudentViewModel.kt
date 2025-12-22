package com.example.myapplication

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class StudentViewModel : ViewModel() {
    private val _studentList = MutableLiveData<MutableList<Student>>()
    val studentList: LiveData<MutableList<Student>> = _studentList

    private val _currentStudent = MutableLiveData<Student>()
    val currentStudent: LiveData<Student> = _currentStudent

    init {
        _studentList.value = mutableListOf()
    }

    fun addStudent(student: Student) {
        val list = _studentList.value ?: mutableListOf()
        list.add(student)
        _studentList.value = list
    }

    fun updateStudent(position: Int, student: Student) {
        val list = _studentList.value ?: mutableListOf()
        if (position >= 0 && position < list.size) {
            list[position] = student
            _studentList.value = list
        }
    }

    fun getStudentAt(position: Int): Student? {
        return _studentList.value?.getOrNull(position)
    }

    fun setCurrentStudent(student: Student) {
        _currentStudent.value = student
    }

    fun setStudentList(list: MutableList<Student>) {
        _studentList.value = list
    }
}
