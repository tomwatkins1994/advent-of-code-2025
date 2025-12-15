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
    val points = input.lines().map { line ->
        line.split(",").let { Point(it[0].toInt(), it[1].toInt()) }
    }

    var maxArea = 0L
    for (i in 0 until points.size) {
        val a = points[i]
        for (j in i + 1 until points.size) {
            val b = points[j]
            val rect = minMax(a, b)
            val area = rect.area()
            if (area > maxArea && !hasCollision(rect, points)) {
                maxArea = area
            }
        }
    }

    return maxArea
}

data class Rect(
    val minX: Int,
    val minY: Int,
    val maxX: Int,
    val maxY: Int
) {
    fun area(): Long {
        return (1 + maxX - minX).toLong() * (1 + maxY - minY).toLong()
    }
}

fun minMax(a: Point, b: Point): Rect {
    return Rect(
        minX = minOf(a.x, b.x),
        minY = minOf(a.y, b.y),
        maxX = maxOf(a.x, b.x),
        maxY = maxOf(a.y, b.y)
    )
}

fun hasCollision(rect: Rect, points: List<Point>): Boolean {
    for (i in 0 until points.size) {
        val compareToRect = minMax(points[i], points[(i + 1) % points.size])
        if (noCollisionBetweenRects(rect, compareToRect)) {
            continue
        }
        return true
    }

    return false
}

fun noCollisionBetweenRects(a: Rect, b: Rect): Boolean {
    return b.maxY < a.minY + 1 || b.minY > a.maxY - 1 || b.maxX < a.minX + 1 || b.minX > a.maxX - 1
}