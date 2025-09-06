import models.*
import services.*
import java.util.Scanner

fun main() {
    val studentService = StudentService()
    val professorService = ProfessorService()
    val courseService = CourseService()
    val gradeService = GradeService(studentService, courseService)

    val scanner = Scanner(System.`in`)
    var running = true

    while (running) {
        println("\nUniversity Management System")
        println("1. Manage Students")
        println("2. Manage Professors")
        println("3. Manage Courses")
        println("4. Manage Grades")
        println("0. Exit")
        print("Choose an option: ")

        when (scanner.nextInt()) {
            1 -> manageStudents(scanner, studentService)
            2 -> manageProfessors(scanner, professorService)
            3 -> manageCourses(scanner, courseService)
            4 -> manageGrades(scanner, gradeService)
            0 -> {
                println("Exiting... Bye!")
                running = false
            }
            else -> println("Invalid option! Try again.")
        }
    }
}

// ==================== Students ====================
fun manageStudents(scanner: Scanner, studentService: StudentService) {
    var back = false
    while (!back) {
        println("\nStudent Management")
        println("1. Add Student")
        println("2. View All Students")
        println("3. Find Student by ID")
        println("4. Update Student")
        println("5. Delete Student")
        println("0. Back")
        print("Choose an option: ")

        when (scanner.nextInt()) {
            1 -> {
                print("Enter ID: "); val id = scanner.nextInt()
                print("Enter Name: "); val name = scanner.next()
                print("Enter Age: "); val age = scanner.nextInt()
                print("Enter Major: "); val major = scanner.next()
                studentService.addStudent(Student(id, name, age, major))
            }
            2 -> println(studentService.getAllStudents())
            3 -> {
                print("Enter ID: "); val id = scanner.nextInt()
                println(studentService.findStudentById(id))
            }
            4 -> {
                print("Enter ID: "); val id = scanner.nextInt()
                print("Enter New Name: "); val name = scanner.next()
                studentService.updateStudent(id, name = name)
            }
            5 -> {
                print("Enter ID: "); val id = scanner.nextInt()
                studentService.deleteStudent(id)
            }
            0 -> back = true
            else -> println("Invalid option!")
        }
    }
}

// ==================== Professors ====================
fun manageProfessors(scanner: Scanner, professorService: ProfessorService) {
    var back = false
    while (!back) {
        println("\nProfessor Management")
        println("1. Add Professor")
        println("2. View All Professors")
        println("3. Find Professor by ID")
        println("4. Update Professor")
        println("5. Delete Professor")
        println("0. Back")
        print("Choose an option: ")

        when (scanner.nextInt()) {
            1 -> {
                print("Enter ID: "); val id = scanner.nextInt()
                print("Enter Name: "); val name = scanner.next()
                print("Enter Department: "); val dept = scanner.next()
                print("Enter Email: "); val email = scanner.next()
                professorService.addProfessor(Professor(id, name, dept, email))
            }
            2 -> println(professorService.getAllProfessors())
            3 -> {
                print("Enter ID: "); val id = scanner.nextInt()
                println(professorService.findProfessorById(id))
            }
            4 -> {
                print("Enter ID: "); val id = scanner.nextInt()
                print("Enter New Name: "); val name = scanner.next()
                professorService.updateProfessor(id, name = name)
            }
            5 -> {
                print("Enter ID: "); val id = scanner.nextInt()
                professorService.deleteProfessor(id)
            }
            0 -> back = true
            else -> println("Invalid option!")
        }
    }
}

// ==================== Courses ====================
fun manageCourses(scanner: Scanner, courseService: CourseService) {
    var back = false
    while (!back) {
        println("\nCourse Management")
        println("1. Add Course")
        println("2. View All Courses")
        println("3. Find Course by ID")
        println("4. Update Course")
        println("5. Delete Course")
        println("0. Back")
        print("Choose an option: ")

        when (scanner.nextInt()) {
            1 -> {
                print("Enter Course ID: "); val id = scanner.nextInt()
                print("Enter Course Name: "); val name = scanner.next()
                print("Enter Credits: "); val credits = scanner.nextInt()
                courseService.addCourse(Course(id, name, credits))
            }
            2 -> println(courseService.getAllCourses())
            3 -> {
                print("Enter ID: "); val id = scanner.nextInt()
                println(courseService.findCourseById(id))
            }
            4 -> {
                print("Enter ID: "); val id = scanner.nextInt()
                print("Enter New Name: "); val name = scanner.next()
                courseService.updateCourse(id, name = name)
            }
            5 -> {
                print("Enter ID: "); val id = scanner.nextInt()
                courseService.deleteCourse(id)
            }
            0 -> back = true
            else -> println("Invalid option!")
        }
    }
}

// ==================== Grades ====================
fun manageGrades(scanner: Scanner, gradeService: GradeService) {
    var back = false
    while (!back) {
        println("\nGrades Management")
        println("1. Add Grade")
        println("2. View Student Grades")
        println("3. Update Grade")
        println("4. Delete Grade")
        println("0. Back")
        print("Choose an option: ")

        when (scanner.nextInt()) {
            1 -> {
                print("Enter Student ID: "); val studentId = scanner.nextInt()
                print("Enter Course ID: "); val courseId = scanner.nextInt()
                print("Enter Grade: "); val grade = scanner.next()
                gradeService.addGrade(Grade(studentId, courseId, grade))
            }
            2 -> {
                print("Enter Student ID: "); val studentId = scanner.nextInt()
                println(gradeService.getGradesForStudent(studentId))
            }
            3 -> {
                print("Enter Student ID: "); val studentId = scanner.nextInt()
                print("Enter Course ID: "); val courseId = scanner.nextInt()
                print("Enter New Grade: "); val grade = scanner.next()
                gradeService.updateGrade(studentId, courseId, grade)
            }
            4 -> {
                print("Enter Student ID: "); val studentId = scanner.nextInt()
                print("Enter Course ID: "); val courseId = scanner.nextInt()
                gradeService.deleteGrade(studentId, courseId)
            }
            0 -> back = true
            else -> println("Invalid option!")
        }
    }
}
