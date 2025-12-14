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
    val greenPoints = getGreenBorderPoints(redPoints)
    val redRectangles = getRectangles(redPoints)
    val bounds = getBoundingBoxes(redPoints + greenPoints)
    val validRectangles = redRectangles.filter { rect ->
        bounds.find { possible -> possible.bounds.contains(rect) } != null
    }
    val biggestRectangle = validRectangles.maxBy { it.width.toLong() * it.height.toLong() }
    val answer = biggestRectangle.size.let { it.width.toLong() * it.height.toLong() }
    return answer
}

//fun getGreenPoints(borderPoints: List<Point>): List<Point> {
//    val xSorted = borderPoints.sortedBy { it.x }.toMutableList()
//    val ySorted = borderPoints.sortedBy { it.y }.toMutableList()
//
//    for (x in xSorted.first().x..xSorted.last().x) {
//
//    }
//
//    val yMin = ySorted.minBy { it.y }
//    val yMax = ySorted.maxBy { it.y }
//
//}

fun getGreenBorderPoints(redPoints: List<Point>): Set<Point> {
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

    val xPaths = mutableMapOf<Int, MutableList<Int>>()
    val xPaths2 = mutableMapOf<Int, MutableList<Int>>()
    var xIndex = 0
    for (x in xSorted.first().x..xSorted.last().x) {
        for (xI in xIndex..xSorted.lastIndex) {
            val point = xSorted[xI]
            xIndex = xI
            if (point.x == x) {
                xPaths.getOrPut(x) { mutableListOf() }.add(point.y)
            } else {
                break
            }
        }
        var prev = -1
        for ((xI, xVal) in xPaths[x]!!.sorted().withIndex()) {
            if (xVal - prev > 1 || xI == xPaths[x]!!.size - 1) {
                xPaths2.getOrPut(x) { mutableListOf() }.add(xVal)
            }
            prev = xVal
        }
        if (xPaths2[x]!!.size > 1 && xPaths2[x]!!.size % 2 > 0) {
            xPaths2[x].let { it?.remove(it[it.size - 2]) }
        }
    }

    val yPaths = mutableMapOf<Int, MutableList<Int>>()
    val yPaths2 = mutableMapOf<Int, MutableList<Int>>()
    var yIndex = 0
    for (y in ySorted.first().y..ySorted.last().y) {
        for (yI in yIndex..ySorted.lastIndex) {
            val point = ySorted[yI]
            yIndex = yI
            if (point.y == y) {
                yPaths.getOrPut(y) { mutableListOf() }.add(point.x)
            } else {
                break
            }
        }
        var prev = -1
        for ((yI, yVal) in yPaths[y]!!.sorted().withIndex()) {
            if (yVal - prev > 1 || yI == yPaths[y]!!.size - 1) {
                yPaths2.getOrPut(y) { mutableListOf() }.add(yVal)
            }
            prev = yVal
        }
        if (yPaths2[y]!!.size > 1 && yPaths2[y]!!.size % 2 > 0) {
            yPaths2[y].let { it?.remove(it[it.size - 2]) }
        }
    }

    return buildList {
        for (point in xSorted) {
            val xValues = yPaths2[point.y]!!
            val yValues = xPaths2[point.x]!!

            val xValue = xValues.filter { it < point.x }.takeIf { it.isNotEmpty() }?.max() ?: point.x
            val yValue = yValues.filter { it < point.y }.takeIf { it.isNotEmpty() }?.max() ?: point.y
            val potentialLeftTopPoints = mutableSetOf<Point>(
                Point(
                    xValue,
                    xPaths2[xValue]!!.filter { it < point.y }.takeIf { it.isNotEmpty() }?.max() ?: point.y,
                ),
                Point(
                    yPaths2[yValue]!!.filter { it < point.x }.takeIf { it.isNotEmpty() }?.max() ?: point.x,
                    yValue
                ),
            )

            for (leftTopPoint in potentialLeftTopPoints) {
                if (find { it.x == leftTopPoint.x && it.y == leftTopPoint.y } != null) {
                    continue
                }

                val xValues2 = yPaths2[leftTopPoint.y]!!
                val yValues2 = xPaths2[leftTopPoint.x]!!

                val leftBottomPoint = Point(
                    leftTopPoint.x,
                    yValues2.filter { it > leftTopPoint.y }.takeIf { it.isNotEmpty() }?.min() ?: leftTopPoint.y
                )
                val rightTopPoint =
                    Point(
                        xValues2.filter { it > leftTopPoint.x }.takeIf { it.isNotEmpty() }?.min() ?: leftTopPoint.x,
                        leftTopPoint.y
                    )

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