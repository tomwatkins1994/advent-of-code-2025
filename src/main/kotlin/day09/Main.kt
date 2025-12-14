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

fun getPart1Answer(input: String): Long {
    val points = input.lines().map { line ->
        line.split(",").let { Point(it[0].toInt(), it[1].toInt()) }
    }
    val biggestRectangle = getBiggestRectangle(points)
    val answer = biggestRectangle.size.let { it.width.toLong() * it.height.toLong() }
    return answer
}

fun getBiggestRectangle(points: List<Point>): Rectangle {
    val rectangles = getRectangles(points)
    val biggestRectangle = rectangles.maxBy { it.width.toLong() * it.height.toLong() }
    return biggestRectangle
}

fun getRectangles(points: List<Point>): List<Rectangle> {
    return buildList {
        for (firstPoint in points) {
            val availablePoints = points.filter { it.x >= firstPoint.x && it.y >= firstPoint.y }
            for (secondPoint in availablePoints) {
                add(
                    Rectangle(
                        firstPoint,
                        Dimension(
                            secondPoint.x - firstPoint.x + 1,
                            secondPoint.y - firstPoint.y + 1
                        )
                    )
                )

            }
        }
    }
}

// Part 2

fun getPart2Answer(input: String): Long {
    val redPoints = input.lines().map { line ->
        line.split(",").let { Point(it[0].toInt(), it[1].toInt()) }
    }
    val greenPoints = getGreenPoints(redPoints)
//    val biggestRectangle = getBiggestRectangle(points)
//    val answer = biggestRectangle.size.let { it.width.toLong() * it.height.toLong() }
    return 0L //answer
}

fun getGreenPoints(redPoints: List<Point>): List<Point> {
    val xSorted = redPoints.sortedBy { it.x }
    val ySorted = redPoints.sortedBy { it.y }

    return buildList {
        for (redPoint in redPoints) {
            ySorted
                .find { it.x == redPoint.x && it.y > redPoint.y }
                .let {
                    if (it !== null) {

                        for (y in redPoint.y + 1..it.y - 1) {
                            add(Point(redPoint.x, y))
                        }
                    }

                }
            xSorted
                .find { it.x > redPoint.x && it.y == redPoint.y }
                .let {
                    if (it !== null) {
                        for (x in redPoint.x + 1..it.x - 1) {
                            add(Point(x, redPoint.y))
                        }
                    }
                }
        }
    }
}