package com.example.myapplication

import androidx.databinding.BaseObservable
import androidx.databinding.Bindable

class StudentFormViewModel : BaseObservable() {
    @get:Bindable
    var mssv: String = ""
        set(value) {
            field = value
            notifyPropertyChanged(BR.mssv)
        }

    @get:Bindable
    var name: String = ""
        set(value) {
            field = value
            notifyPropertyChanged(BR.name)
        }

    @get:Bindable
    var phone: String = ""
        set(value) {
            field = value
            notifyPropertyChanged(BR.phone)
        }

    @get:Bindable
    var address: String = ""
        set(value) {
            field = value
            notifyPropertyChanged(BR.address)
        }

    fun getStudent(): Student {
        return Student(mssv, name, phone, address)
    }

    fun setStudent(student: Student) {
        mssv = student.mssv
        name = student.name
        phone = student.phone
        address = student.address
    }

    fun clear() {
        mssv = ""
        name = ""
        phone = ""
        address = ""
    }
}
