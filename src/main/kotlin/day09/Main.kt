package day09

import java.awt.Dimension
import java.awt.Point
import java.awt.Rectangle
import java.io.File

fun main() {
    val input = File("src/main/kotlin/day09/input.txt").readText()
    val pt1Answer = getPart1Answer(input)
    println(pt1Answer)
}

fun getPart1Answer(input: String): Int {
    val biggestRectangle = getBiggestRectangle(input)
    val answer = biggestRectangle.size.let { it.width * it.height }
    return answer
}

fun getBiggestRectangle(input: String): Rectangle {
    val rectangle = Rectangle(Point(0, 0), Dimension(5, 5))
    return rectangle
}

//fun getRectangles(points: List<Point>): List<Rectangle> {}