package day09

import io.kotest.matchers.shouldBe
import org.junit.jupiter.api.Test
import java.awt.Point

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
}