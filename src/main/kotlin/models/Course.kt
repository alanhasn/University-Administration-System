package models

data class Course(
    val courseId: Int,
    var courseName: String,
    var credits: Int,
    var professorId: Int? = null
)
