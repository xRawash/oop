package com.example.assignment2

abstract class Shape(var color: String) {
    abstract fun getArea(): Double

    override fun toString(): String = "Shape(color=$color)"
}

class Rectangle1(
    color: String,
    var length: Int,
    var width: Int
) : Shape(color) {

    override fun getArea(): Double = (length * width).toDouble()

    override fun toString(): String = "Rectangle(color=$color, length=$length, width=$width)"
}

class Triangle1(
    color: String,
    var base: Int,
    var height: Int
) : Shape(color) {

    override fun getArea(): Double = 0.5 * base * height

    override fun toString(): String = "Triangle(color=$color, base=$base, height=$height)"
}

fun main() {
    val shapes: List<Shape> = listOf(
        Rectangle1("Red", 5, 4),
        Triangle1("Green", 6, 3)
    )

    for (shape in shapes) {
        println("$shape -> Area = ${shape.getArea()}")
    }
}