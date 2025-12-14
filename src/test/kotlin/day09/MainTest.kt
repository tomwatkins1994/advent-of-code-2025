package day09

import io.kotest.matchers.shouldBe
import org.junit.jupiter.api.Test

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
        val pt1Answer = getPart1Answer(input)
        pt1Answer shouldBe 50
    }
}