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
    val xSorted = points.sortedBy { it.x }.toMutableList()
    val ySorted = points.sortedBy { it.y }.toMutableList()
    var count = 1

    val xPaths = mutableMapOf<Int, Pair<Int, Int>>()
    val yPaths = mutableMapOf<Int, Pair<Int, Int>>()

    val minX = xSorted.first().x
    val maxX = xSorted.last().x

    var xIndex = 0
    for (x in minX..maxX) {
        var minY = Int.MAX_VALUE
        var maxY = 0
        for (xI in xIndex..xSorted.lastIndex) {
            val point = xSorted[xI]
            xIndex = xI
            if (point.x > x || xI == xSorted.lastIndex) {
                xPaths[x] = minY to maxY
                break
            }
            if (point.y < minY) minY = point.y
            if (point.y > maxY) maxY = point.y
        }
    }

    val minY = ySorted.first().y
    val maxY = ySorted.last().y
    var yIndex = 0
    for (y in minY..maxY) {
        var minX = Int.MAX_VALUE
        var maxX = 0
        for (yI in yIndex..ySorted.lastIndex) {
            val point = ySorted[yI]
            yIndex = yI
            if (point.y > y || yI == ySorted.lastIndex) {
                yPaths[y] = minX to maxX
                break
            }
            if (point.x < minX) minX = point.x
            if (point.x > maxX) maxX = point.x
        }
    }

    return buildList {
        for (point in xSorted) {
            println(count)
            count++

            val xValues = yPaths[point.y]!!
            val yValues = xPaths[point.x]!!

            val leftTopPoint = Point(xValues.first, yValues.first)
            val leftMinPoint = Point(xValues.first, point.y)
            val topMinPoint = Point(point.x, yValues.first)
            if (find {
                    (it.x == leftTopPoint.x && it.y == leftTopPoint.y)
                            || (it.x == leftMinPoint.x && it.y == leftMinPoint.y)
                            || (it.x == topMinPoint.x && it.y == topMinPoint.y)
                } != null) {
                continue
            }

            val leftBottomPoint = Point(xValues.first, yValues.second)
            val rightTopPoint = Point(xValues.second, yValues.first)

            add(
                Rectangle(
                    leftTopPoint,
                    Dimension(
                        rightTopPoint.x - leftTopPoint.x + 1,
                        leftBottomPoint.y - leftTopPoint.y + 1
                    )
                )
            )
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