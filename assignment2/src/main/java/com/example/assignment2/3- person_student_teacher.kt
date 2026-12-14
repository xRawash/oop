package com.example.assignment2

open class Person(var name: String, var address: String) {
    override fun toString(): String = "$name($address)"
}

class Student(name: String, address: String) : Person(name, address) {
    var numCourses: Int = 0
    val courses: MutableList<String> = mutableListOf()
    val grades: MutableList<Int> = mutableListOf()

    override fun toString(): String = "Student: ${super.toString()}"

    fun addCourseGrade(course: String, grade: Int) {
        courses.add(course)
        grades.add(grade)
        numCourses++
    }

    fun printGrades() {
        print("$name's grades: ")
        for (i in courses.indices) {
            print("${courses[i]}:${grades[i]} ")
        }
        println()
    }

    fun getAverageGrades(): Double {
        if (grades.isEmpty()) return 0.0
        return grades.average()
    }
}

class Teacher(name: String, address: String) : Person(name, address) {
    var numCourses: Int = 0
    val courses: MutableList<String> = mutableListOf()

    override fun toString(): String = "Teacher: ${super.toString()}"

    fun addCourse(course: String): Boolean {
        if (course in courses) return false
        courses.add(course)
        numCourses++
        return true
    }

    fun removeCourse(course: String): Boolean {
        if (course !in courses) return false
        courses.remove(course)
        numCourses--
        return true
    }
}

fun main() {
    val student = Student("Ali", "Cairo")
    student.addCourseGrade("Kotlin", 95)
    student.addCourseGrade("Android", 85)
    println(student)
    student.printGrades()
    println("Average: ${student.getAverageGrades()}")

    val teacher = Teacher("Mohamed", "Alexandria")
    println(teacher)
    println("Add Kotlin: ${teacher.addCourse("Kotlin")}")
    println("Add Kotlin again: ${teacher.addCourse("Kotlin")}")
    println("Remove Math: ${teacher.removeCourse("Math")}")
    println("Remove Kotlin: ${teacher.removeCourse("Kotlin")}")
}