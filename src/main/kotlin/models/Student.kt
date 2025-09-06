package models

data class Student(
    val id: Int,
    var name: String,
    var age: Int,
    var major: String,
    var gpa: Double = 0.0
)