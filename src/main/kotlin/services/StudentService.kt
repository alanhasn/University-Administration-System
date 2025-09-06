package services

import models.Student
import utils.runAsync
import utils.runWithResult

class StudentService {
    private val students = mutableListOf<Student>()

    fun addStudent(student: Student) {
        runAsync("Add Student") {
            students.add(student)
        }
    }

    fun getAllStudents(): List<Student> =
        runWithResult("Get All Students") { students.toList() }

    fun findStudentById(id: Int): Student? =
        runWithResult("Find Student") { students.find { it.id == id } }

    fun updateStudent(id: Int, name: String? = null, age: Int? = null, major: String? = null, gpa: Double? = null) {
        runAsync("Update Student") {
            val student = students.find { it.id == id }
            if (student != null) {
                name?.let { student.name = it }
                age?.let { student.age = it }
                major?.let { student.major = it }
                gpa?.let { student.gpa = it }
                println("Student updated: $student")
            } else {
                println("Student not found!")
            }
        }
    }

    fun deleteStudent(id: Int) {
        runAsync("Delete Student") {
            val removed = students.removeIf { it.id == id }
            if (removed) println("Student with id=$id deleted")
            else println("Student not found!")
        }
    }
}
