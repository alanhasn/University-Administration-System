package services

import models.Professor
import utils.runAsync
import utils.runWithResult

class ProfessorService {
    private val professors = mutableListOf<Professor>()

    fun addProfessor(professor: Professor) {
        runAsync("Add Professor") {
            professors.add(professor)
        }
    }

    fun getAllProfessors(): List<Professor> =
        runWithResult("Get All Professors") { professors.toList() }

    fun findProfessorById(id: Int): Professor? =
        runWithResult("Find Professor") { professors.find { it.id == id } }

    fun updateProfessor(id: Int, name: String? = null, department: String? = null, email: String? = null) {
        runAsync("Update Professor") {
            val professor = professors.find { it.id == id }
            if (professor != null) {
                name?.let { professor.name = it }
                department?.let { professor.department = it }
                email?.let { professor.email = it }
                println("Professor updated: $professor")
            } else {
                println("Professor not found!")
            }
        }
    }

    fun deleteProfessor(id: Int) {
        runAsync("Delete Professor") {
            val removed = professors.removeIf { it.id == id }
            if (removed) println("Professor with id=$id deleted")
            else println("Professor not found!")
        }
    }
}
