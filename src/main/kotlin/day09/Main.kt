package day09

import java.awt.Dimension
import java.awt.Point
import java.awt.Rectangle
import java.io.File

fun main() {
    val input = File("src/main/kotlin/day09/input.txt").readText()

    val pt1Answer = getPart1Answer(input)
    println("Part 1: $pt1Answer")

    val pt2Answer = getPart2Answer(input)
    println("Part 2: $pt2Answer")
}

// Part 1

fun getPart1Answer(input: String): Long {
    val points = input.lines().map { line ->
        line.split(",").let { Point(it[0].toInt(), it[1].toInt()) }
    }
    val rectangles = getRectangles(points)
    val biggestRectangle = rectangles.maxBy { it.width.toLong() * it.height.toLong() }
    val answer = biggestRectangle.size.let { it.width.toLong() * it.height.toLong() }
    return answer
}

// Part 2

fun getPart2Answer(input: String): Long {
    val redPoints = input.lines().map { line ->
        line.split(",").let { Point(it[0].toInt(), it[1].toInt()) }
    }
    val greenPoints = getGreenPoints(redPoints)
    val redRectangles = getRectangles(redPoints)
    val bounds = getBoundingBoxes(redPoints + greenPoints)
    val validRectangles = redRectangles.filter { rect ->
        bounds.find { possible -> possible.bounds.contains(rect) } != null
    }
    val biggestRectangle = validRectangles.maxBy { it.width.toLong() * it.height.toLong() }
    val answer = biggestRectangle.size.let { it.width.toLong() * it.height.toLong() }
    return answer
}

fun getGreenPoints(redPoints: List<Point>): Set<Point> {
    val xSorted = redPoints.sortedBy { it.x }
    val ySorted = redPoints.sortedBy { it.y }

    return buildSet {
        for (redPoint in redPoints) {
            val nextX = xSorted
                .find { it.x > redPoint.x && it.y == redPoint.y }
            if (nextX !== null) {
                for (x in redPoint.x + 1..nextX.x - 1) {
                    add(Point(x, redPoint.y))
                }
            }

            val nextY = ySorted
                .find { it.x == redPoint.x && it.y > redPoint.y }
            if (nextY !== null) {
                for (y in redPoint.y + 1..nextY.y - 1) {
                    add(Point(redPoint.x, y))
                }
            }
        }
    }
}

fun getBoundingBoxes(points: List<Point>): List<Rectangle> {
    val xSorted = points.sortedByDescending { it.x }.toMutableList()
    val ySorted = points.sortedByDescending { it.y }.toMutableList()
    var count = 1

    val xPaths = mutableMapOf<Int, Int>()
    val yPaths = mutableMapOf<Int, Int>()

    val minX = xSorted.last().x
    val maxX = xSorted.first().x

    val minY = ySorted.last().y
    val maxY = ySorted.first().y

    for (x in minX..maxX) {
        val y = ySorted.find { it.x == x }!!.y
        xPaths[x] = y
        ySorted.remove(Point(x, y))
    }

    for (y in minY..maxY) {
        val x = xSorted.find { it.y == y }!!.x
        yPaths[y] = x
        xSorted.remove(Point(x, y))
    }

    return buildList {
        for (point in points) {
            println(count)
            count++
            val nextX = yPaths[point.y]
            val nextY = xPaths[point.x]

            if (nextX !== null && nextY !== null) {
                add(
                    Rectangle(
                        point,
                        Dimension(
                            nextX - point.x + 1,
                            nextY - point.y + 1
                        )
                    )
                )
            }
        }
    }
}

// Common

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