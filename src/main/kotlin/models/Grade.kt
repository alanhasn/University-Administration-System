package models

data class Grade(
    val studentId: Int,
    val courseId: Int,
    var grade: String
)