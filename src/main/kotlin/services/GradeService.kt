package services

import models.Grade
import models.Student

class GradeService(
    private val studentService: StudentService,
    private val courseService: CourseService
) {
    private val grades = mutableListOf<Grade>()

    fun addGrade(grade: Grade) {
        grades.add(grade)
        updateStudentGPA(grade.studentId)
    }

    fun getGradesForStudent(studentId: Int): List<Grade> =
        grades.filter { it.studentId == studentId }

    fun updateGrade(studentId: Int, courseId: Int, newGrade: String) {
        val grade = grades.find { it.studentId == studentId && it.courseId == courseId }
        if (grade != null) {
            grade.grade = newGrade
            updateStudentGPA(studentId)
        }
    }

    fun deleteGrade(studentId: Int, courseId: Int) {
        grades.removeIf { it.studentId == studentId && it.courseId == courseId }
        updateStudentGPA(studentId)
    }

    // 🔹 حساب المعدل
    private fun updateStudentGPA(studentId: Int) {
        val student = studentService.findStudentById(studentId) ?: return
        val studentGrades = grades.filter { it.studentId == studentId }

        if (studentGrades.isNotEmpty()) {
            val numericGrades = studentGrades.map { convertGradeToPoints(it.grade) }
            student.gpa = numericGrades.average()
        } else {
            student.gpa = 0.0
        }
    }

    private fun convertGradeToPoints(grade: String): Double {
        return when (grade.uppercase()) {
            "A" -> 4.0
            "B" -> 3.0
            "C" -> 2.0
            "D" -> 1.0
            "F" -> 0.0
            else -> grade.toDoubleOrNull() ?: 0.0
        }
    }
}
