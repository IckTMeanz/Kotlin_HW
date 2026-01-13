
package com.example.studentjson

import java.io.Serializable

data class Student(
    val hoten: String,
    val mssv: String,
    val ngaysinh: String,
    val email: String,
    val thumbnail: String
) : Serializable
