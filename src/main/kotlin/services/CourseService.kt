package services

import models.Course
import utils.runAsync
import utils.runWithResult

class CourseService {
    private val courses = mutableListOf<Course>()

    fun addCourse(course: Course) {
        runAsync("Add Course") {
            courses.add(course)
        }
    }

    fun getAllCourses(): List<Course> =
        runWithResult("Get All Courses") { courses.toList() }

    fun findCourseById(courseId: Int): Course? =
        runWithResult("Find Course") { courses.find { it.courseId == courseId } }

    fun updateCourse(courseId: Int, name: String? = null, credits: Int? = null, professorId: Int? = null) {
        runAsync("Update Course") {
            val course = courses.find { it.courseId == courseId }
            if (course != null) {
                name?.let { course.courseName = it }
                credits?.let { course.credits = it }
                professorId?.let { course.professorId = it }
                println("Course updated: $course")
            } else {
                println("Course not found!")
            }
        }
    }

    fun deleteCourse(courseId: Int) {
        runAsync("Delete Course") {
            val removed = courses.removeIf { it.courseId == courseId }
            if (removed) println("Course with id=$courseId deleted")
            else println("Course not found!")
        }
    }
}
