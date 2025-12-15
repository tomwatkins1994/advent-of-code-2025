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
    val rectangles = getRectanglesInArea(redPoints, greenPoints)
    val biggestRectangle = rectangles.maxBy { it.width.toLong() * it.height.toLong() }
    val answer = biggestRectangle.size.let { it.width.toLong() * it.height.toLong() }
    return answer
}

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

data class Node(
    val leftPoint: Point?,
    val rightPoint: Point?,
    val topPoint: Point?,
    val bottomPoint: Point?
)

fun getRectanglesInArea(redPoints: List<Point>, greenPoints: Set<Point>): Set<Rectangle> {
    val xSorted = redPoints.sortedBy { it.x }.toMutableList()
    val ySorted = redPoints.sortedBy { it.y }.toMutableList()

    val xPaths = mutableMapOf<Int, MutableList<Int>>()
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
    }

    val yPaths = mutableMapOf<Int, MutableList<Int>>()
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
    }

    val greenPointsToAdd = mutableListOf<Point>()

    val redNodes = buildMap {
        redPoints.forEach { point ->
            val leftPoint = if (greenPoints.contains(Point(point.x - 1, point.y))) {
                val nextX = yPaths[point.y]
                    ?.filter { it < point.x }
                    ?.maxOrNull()
                if (nextX !== null) {
                    Point(nextX, point.y)
                } else {
                    val nextGreenPoint = greenPoints
                        .filter { it.x < point.x && it.y == point.y }
                        .maxByOrNull { it.x }
                    if (nextGreenPoint !== null) {
                        greenPointsToAdd.add(nextGreenPoint)
                        nextGreenPoint
                    } else {
                        null
                    }
                }
            } else {
                null
            }
            val rightPoint = if (greenPoints.contains(Point(point.x + 1, point.y))) {
                val nextX = yPaths[point.y]
                    ?.filter { it > point.x }
                    ?.minOrNull()
                if (nextX !== null) Point(nextX, point.y) else null
            } else {
                val nextGreenPoint = greenPoints
                    .filter { it.x > point.x && it.y == point.y }
                    .minByOrNull { it.x }
                if (nextGreenPoint !== null) {
                    greenPointsToAdd.add(nextGreenPoint)
                    nextGreenPoint
                } else {
                    null
                }
            }
            val topPoint = if (greenPoints.contains(Point(point.x, point.y - 1))) {
                val nextY = xPaths[point.x]
                    ?.filter { it < point.y }
                    ?.maxOrNull()
                if (nextY !== null) Point(point.x, nextY) else null
            } else {
                val nextGreenPoint = greenPoints
                    .filter { it.x == point.x && it.y < point.y }
                    .maxByOrNull { it.y }
                if (nextGreenPoint !== null) {
                    greenPointsToAdd.add(nextGreenPoint)
                    nextGreenPoint
                } else {
                    null
                }
            }
            val bottomPoint = if (greenPoints.contains(Point(point.x, point.y + 1))) {
                val nextY = xPaths[point.x]
                    ?.filter { it > point.y }
                    ?.minOrNull()
                if (nextY !== null) Point(point.x, nextY) else null
            } else {
                val nextGreenPoint = greenPoints
                    .filter { it.x == point.x && it.y > point.y }
                    .minByOrNull { it.y }
                if (nextGreenPoint !== null) {
                    greenPointsToAdd.add(nextGreenPoint)
                    nextGreenPoint
                } else {
                    null
                }
            }

            set(
                point,
                Node(
                    leftPoint,
                    rightPoint,
                    topPoint,
                    bottomPoint
                )
            )
        }
    }

    return buildSet {
        for (redNode in redNodes) {
            // Look for an opposite corner
            val (leftPoint, rightPoint, topPoint, bottomPoint) = redNode.value
            if (leftPoint != null) {
                val leftNode = redNodes[leftPoint]!!
                if (leftNode.bottomPoint != null) {
                    add(
                        Rectangle(
                            leftPoint,
                            Dimension(
                                redNode.key.x - leftPoint.x + 1,
                                leftNode.bottomPoint.y - leftPoint.y + 1
                            )
                        )
                    )
                }
                if (leftNode.topPoint != null) {
                    add(
                        Rectangle(
                            leftNode.topPoint,
                            Dimension(
                                redNode.key.x - leftPoint.x + 1,
                                leftPoint.y - leftNode.topPoint.y + 1
                            )
                        )
                    )
                }
            }
            if (rightPoint != null) {
                val rightNode = redNodes[rightPoint]!!
                if (rightNode.bottomPoint != null) {
                    val bottomLeftPoint = Point(
                        redNode.key.x,
                        redNode.key.y + (rightNode.bottomPoint.y - rightPoint.y)
                    )
                    if (redNodes[bottomLeftPoint] != null || greenPoints.contains(bottomLeftPoint)) {
                        add(
                            Rectangle(
                                redNode.key,
                                Dimension(
                                    rightPoint.x - redNode.key.x + 1,
                                    rightNode.bottomPoint.y - rightPoint.y + 1
                                )
                            )
                        )
                    }
                }
                if (rightNode.topPoint != null) {
                    val topLeftPoint = Point(
                        redNode.key.x,
                        redNode.key.y - (rightPoint.y - rightNode.topPoint.y)
                    )
                    if (redNodes[topLeftPoint] != null || greenPoints.contains(topLeftPoint)) {
                        add(
                            Rectangle(
                                topLeftPoint,
                                Dimension(
                                    rightPoint.x - redNode.key.x + 1,
                                    rightPoint.y - rightNode.topPoint.y + 1
                                )
                            )
                        )
                    }
                }
            }
            if (topPoint != null) {
                val topNode = redNodes[topPoint]!!
                if (topNode.leftPoint != null) {
                    val bottomLeftPoint = Point(
                        redNode.key.x - (redNode.key.x - topNode.leftPoint.x),
                        redNode.key.y
                    )
                    if (redNodes[bottomLeftPoint] != null || greenPoints.contains(bottomLeftPoint)) {
                        add(
                            Rectangle(
                                topNode.leftPoint,
                                Dimension(
                                    redNode.key.x - topNode.leftPoint.x + 1,
                                    redNode.key.y - topPoint.y + 1
                                )
                            )
                        )
                    }
                }
                if (topNode.rightPoint != null) {
                    val bottomRightPoint = Point(
                        redNode.key.x + (topNode.rightPoint.x - redNode.key.x),
                        redNode.key.y
                    )
                    if (redNodes[bottomRightPoint] != null || greenPoints.contains(bottomRightPoint)) {
                        add(
                            Rectangle(
                                topPoint,
                                Dimension(
                                    topNode.rightPoint.x - redNode.key.x + 1,
                                    redNode.key.y - topPoint.y + 1
                                )
                            )
                        )
                    }
                }
            }
            if (bottomPoint != null) {
                val bottomNode = redNodes[bottomPoint]!!
                if (bottomNode.leftPoint != null) {
                    val topLeftPoint = Point(
                        redNode.key.x - (redNode.key.x - bottomNode.leftPoint.x),
                        redNode.key.y
                    )
                    if (redNodes[topLeftPoint] != null || greenPoints.contains(topLeftPoint)) {
                        add(
                            Rectangle(
                                topLeftPoint,
                                Dimension(
                                    redNode.key.x - bottomNode.leftPoint.x + 1,
                                    bottomPoint.y - redNode.key.y + 1
                                )
                            )
                        )
                    }
                }
                if (bottomNode.rightPoint != null) {
                    val topRightPoint = Point(
                        redNode.key.x + (bottomNode.rightPoint.x - redNode.key.x),
                        redNode.key.y
                    )
                    if (redNodes[topRightPoint] != null || greenPoints.contains(topRightPoint)) {
                        add(
                            Rectangle(
                                redNode.key,
                                Dimension(
                                    bottomNode.rightPoint.x - redNode.key.x + 1,
                                    bottomPoint.y - redNode.key.y + 1
                                )
                            )
                        )
                    }
                }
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