package day09

import io.kotest.matchers.collections.shouldContainExactlyInAnyOrder
import io.kotest.matchers.shouldBe
import org.junit.jupiter.api.Test
import java.awt.Dimension
import java.awt.Point
import java.awt.Rectangle

class MainTest {
    @Test
    fun `pt 1 acceptance test based on known input and output`() {
        val input = """
            7,1
            11,1
            11,7
            9,7
            9,5
            2,5
            2,3
            7,3
        """.trimIndent()
        val answer = getPart1Answer(input)
        answer shouldBe 50
    }

    @Test
    fun `pt 2 acceptance test based on known input and output`() {
        val input = """
            7,1
            11,1
            11,7
            9,7
            9,5
            2,5
            2,3
            7,3
        """.trimIndent()
        val answer = getPart2Answer(input)
        answer shouldBe 24
    }

    @Test
    fun `get all green border points for example`() {
        val input = """
            7,1
            11,1
            11,7
            9,7
            9,5
            2,5
            2,3
            7,3
        """.trimIndent()
        val redPoints = input.lines().map { line ->
            line.split(",").let { Point(it[0].toInt(), it[1].toInt()) }
        }
        val greenPoints = getGreenBorderPoints(redPoints).sortedBy { it.y }
        greenPoints.size shouldBe 22
    }

    @Test
    fun `get bounding boxes for example`() {
        val input = """
            7,1
            11,1
            11,7
            9,7
            9,5
            2,5
            2,3
            7,3
        """.trimIndent()
        val redPoints = input.lines().map { line ->
            line.split(",").let { Point(it[0].toInt(), it[1].toInt()) }
        }
        val greenPoints = getGreenBorderPoints(redPoints).sortedBy { it.y }
        val bounds = getBoundingBoxes(redPoints + greenPoints)
        bounds shouldBe listOf(
            Rectangle(Point(2, 3), Dimension(10, 3)),
            Rectangle(Point(7, 1), Dimension(5, 5)),
            Rectangle(Point(9, 1), Dimension(3, 7))
        )
    }

    @Test
    fun `get bounding boxes for example with extra`() {
        val input = """
            2,1
            4,1
            7,1
            11,1
            11,7
            9,7
            9,5
            2,5
            2,3
            7,3
        """.trimIndent()
        val redPoints = input.lines().map { line ->
            line.split(",").let { Point(it[0].toInt(), it[1].toInt()) }
        }
        val greenPoints = getGreenBorderPoints(redPoints).sortedBy { it.y }
        val bounds = getBoundingBoxes(redPoints + greenPoints)
        bounds shouldBe listOf(
            Rectangle(Point(2, 1), Dimension(3, 5)),
            Rectangle(Point(2, 3), Dimension(10, 3)),
            Rectangle(Point(7, 1), Dimension(5, 5)),
            Rectangle(Point(9, 1), Dimension(3, 7))
        )
    }

    @Test
    fun `get edges for example`() {
        val input = """
            7,1
            11,1
            11,7
            9,7
            9,5
            2,5
            2,3
            7,3
        """.trimIndent()
        val redPoints = input.lines().map { line ->
            line.split(",").let { Point(it[0].toInt(), it[1].toInt()) }
        }
        val edges = getEdges(redPoints)
        edges shouldContainExactlyInAnyOrder setOf(
            Point(7, 1) to Point(11, 1),
            Point(7, 1) to Point(7, 3),
            Point(11, 1) to Point(11, 7),
            Point(9, 7) to Point(11, 7),
            Point(9, 5) to Point(9, 7),
            Point(2, 5) to Point(9, 5),
            Point(2, 3) to Point(7, 3),
            Point(2, 3) to Point(2, 5)
        )
    }

    @Test
    fun `get edges for example with extra`() {
        val input = """
            2,1
            4,1
            4,3
            7,1
            11,1
            11,7
            9,7
            9,5
            2,5
            2,3
            7,3
        """.trimIndent()
        val redPoints = input.lines().map { line ->
            line.split(",").let { Point(it[0].toInt(), it[1].toInt()) }
        }
        val edges = getEdges(redPoints)
        edges shouldContainExactlyInAnyOrder setOf(
            Point(2, 1) to Point(2, 3),
            Point(2, 1) to Point(4, 1),
            Point(4, 1) to Point(4, 3),
            Point(4, 3) to Point(7, 3),
            Point(7, 1) to Point(7, 3),
            Point(7, 1) to Point(11, 1),
            Point(11, 1) to Point(11, 7),
            Point(9, 7) to Point(11, 7),
            Point(9, 5) to Point(9, 7),
            Point(2, 5) to Point(9, 5),
            Point(2, 3) to Point(2, 5)
        )
    }

    @Test
    fun `get rectangles in area for example`() {
        val input = """
            7,1
            11,1
            11,7
            9,7
            9,5
            2,5
            2,3
            7,3
        """.trimIndent()
        val redPoints = input.lines().map { line ->
            line.split(",").let { Point(it[0].toInt(), it[1].toInt()) }
        }
        val greenPoints = getGreenBorderPoints(redPoints).sortedBy { it.y }
        val rectangles = getRectanglesInArea(redPoints, greenPoints)
        rectangles shouldContainExactlyInAnyOrder setOf(
            Rectangle(Point(2, 3), Dimension(6, 3)),
            Rectangle(Point(2, 3), Dimension(8, 3)),
            Rectangle(Point(7, 1), Dimension(3, 5)),
            Rectangle(Point(7, 1), Dimension(5, 3)),
            Rectangle(Point(7, 3), Dimension(3, 3)),
//            Rectangle(Point(9, 5), Dimension(1, 3)),
            Rectangle(Point(9, 1), Dimension(3, 7)),
            Rectangle(Point(9, 5), Dimension(3, 3)),
            Rectangle(Point(11, 1), Dimension(1, 7))

        )
    }
}