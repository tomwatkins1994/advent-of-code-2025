package day08

import io.kotest.matchers.shouldBe
import org.junit.jupiter.api.Nested
import org.junit.jupiter.api.Test

class MainTest {
    @Nested
    inner class GetAnswerTest {
        @Test
        fun `part 1 acceptance test based on know input and output`() {
            val input = """
                162,817,812
                57,618,57
                906,360,560
                592,479,940
                352,342,300
                466,668,158
                542,29,236
                431,825,988
                739,650,466
                52,470,668
                216,146,977
                819,987,18
                117,168,530
                805,96,715
                346,949,466
                970,615,88
                941,993,340
                862,61,35
                984,92,344
                425,690,689
            """.trimIndent()
            val answer = getPart1Answer(input, 10)
            answer shouldBe 40
        }

        @Test
        fun `part 2 acceptance test based on know input and output`() {
            val input = """
                162,817,812
                57,618,57
                906,360,560
                592,479,940
                352,342,300
                466,668,158
                542,29,236
                431,825,988
                739,650,466
                52,470,668
                216,146,977
                819,987,18
                117,168,530
                805,96,715
                346,949,466
                970,615,88
                941,993,340
                862,61,35
                984,92,344
                425,690,689
            """.trimIndent()
            val answer = getPart2Answer(input)
            answer shouldBe 25272
        }
    }

    @Nested
    inner class GetPositionFromLineTest {
        @Test
        fun `should be able to get x y and z coords from line`() {
            val position = getPositionFromLine("1,2,3")
            position shouldBe Position(1, 2, 3)
        }
    }

    @Nested
    inner class GetStraightLineDistanceBetweenPositionsTest {
        @Test
        fun `two equal positions should return 0`() {
            val distance = getStraightLineDistanceBetweenPositions(
                Position(1, 2, 3),
                Position(1, 2, 3)
            )
            distance shouldBe 0.0
        }

        @Test
        fun `get the distance between two positions when 2 coords are the same`() {
            val distance = getStraightLineDistanceBetweenPositions(
                Position(1, 2, 3),
                Position(2, 2, 3)
            )
            distance shouldBe 1
        }

        @Test
        fun `get the distance between two positions`() {
            val distance = getStraightLineDistanceBetweenPositions(
                Position(1, 2, 3),
                Position(3, 4, 4)
            )
            distance shouldBe 3
        }
    }

    @Nested
    inner class GetNearestPairTest {
        @Test
        fun `get pair when only 2 junctions`() {
            val pair = getNearestPair(
                listOf(
                    Position(1, 2, 3),
                    Position(2, 3, 4)
                ), emptySet()
            )
            pair shouldBe Pair(
                Position(1, 2, 3),
                Position(2, 3, 4)
            )
        }

        @Test
        fun `get pair between 3 junctions`() {
            val pair = getNearestPair(
                listOf(
                    Position(1, 2, 3),
                    Position(5, 6, 7),
                    Position(2, 3, 4)
                ),
                emptySet()
            )
            pair shouldBe Pair(
                Position(1, 2, 3),
                Position(2, 3, 4)
            )
        }

        @Test
        fun `get pair between 3 junctions, excluding already found pair`() {
            val pair = getNearestPair(
                listOf(
                    Position(1, 2, 3),
                    Position(2, 3, 4),
                    Position(5, 6, 7),
                ),
                setOf(
                    Pair(
                        Position(1, 2, 3),
                        Position(2, 3, 4)
                    )
                )
            )
            pair shouldBe Pair(
                Position(2, 3, 4),
                Position(5, 6, 7)
            )
        }
    }

    @Nested
    inner class GetCircuitsTest {
        @Test
        fun `get single circuit for 1 pair`() {
            val circuits = getCircuits(
                listOf(
                    Position(1, 2, 3),
                    Position(2, 3, 4)
                ),
                1
            )
            circuits.size shouldBe 1
            circuits[0] shouldBe listOf(
                Position(1, 2, 3),
                Position(2, 3, 4)
            )
        }

        @Test
        fun `get 2 circuits for 1 pair`() {
            val circuits = getCircuits(
                listOf(
                    Position(1, 2, 3),
                    Position(2, 3, 4),
                    Position(5, 6, 7),
                ),
                1
            )
            circuits shouldBe listOf(
                listOf(
                    Position(1, 2, 3),
                    Position(2, 3, 4)
                ),
                listOf(
                    Position(5, 6, 7)
                )
            )
        }

        @Test
        fun `get single circuit for 2 pair`() {
            val circuits = getCircuits(
                listOf(
                    Position(1, 2, 3),
                    Position(2, 3, 4),
                    Position(5, 6, 7),
                ),
                2
            )
            circuits.size shouldBe 1
            circuits[0] shouldBe listOf(
                Position(1, 2, 3),
                Position(2, 3, 4),
                Position(5, 6, 7),
            )
        }

        @Test
        fun `get 2 circuits for 2 pairs out far from each other`() {
            val circuits = getCircuits(
                listOf(
                    Position(1, 2, 3),
                    Position(2, 3, 4),
                    Position(5, 6, 7),
                    Position(6, 7, 8),
                ),
                2
            )
            circuits shouldBe listOf(
                listOf(
                    Position(1, 2, 3),
                    Position(2, 3, 4)
                ),
                listOf(
                    Position(5, 6, 7),
                    Position(6, 7, 8)
                )
            )
        }

        @Test
        fun `get 1 circuit for 3 pairs out far from each other`() {
            val circuits = getCircuits(
                listOf(
                    Position(1, 2, 3),
                    Position(2, 3, 4),
                    Position(5, 6, 7),
                    Position(6, 7, 8),
                ),
                3
            )
            circuits shouldBe listOf(
                listOf(
                    Position(1, 2, 3),
                    Position(2, 3, 4),
                    Position(5, 6, 7),
                    Position(6, 7, 8)
                )
            )
        }
    }

    @Nested
    inner class CombineCircuitsTest {
        @Test
        fun `return 1 circuit if only 1 is passed in`() {
            val circuits = listOf(
                mutableSetOf(
                    Position(1, 2, 3),
                    Position(2, 3, 4)
                )
            )
            val combinedCircuits = combineCircuits(circuits)
            combinedCircuits shouldBe circuits
        }

        @Test
        fun `combine 2 circuits`() {
            val circuits = listOf(
                mutableSetOf(
                    Position(1, 2, 3),
                    Position(2, 3, 4),
                    Position(5, 6, 7)
                ),
                mutableSetOf(
                    Position(5, 6, 7),
                    Position(6, 7, 8),
                )
            )
            val combinedCircuits = combineCircuits(circuits)
            combinedCircuits shouldBe listOf(
                mutableSetOf(
                    Position(1, 2, 3),
                    Position(2, 3, 4),
                    Position(5, 6, 7),
                    Position(6, 7, 8),
                )
            )
        }

        @Test
        fun `combine 3 circuits but with 1 not overlapping`() {
            val circuits = listOf(
                mutableSetOf(
                    Position(1, 2, 3),
                    Position(2, 3, 4),
                    Position(5, 6, 7)
                ),
                mutableSetOf(
                    Position(5, 6, 7),
                    Position(6, 7, 8),
                ),
                mutableSetOf(
                    Position(7, 8, 9),
                    Position(8, 9, 10),
                )
            )
            val combinedCircuits = combineCircuits(circuits)
            combinedCircuits shouldBe listOf(
                mutableSetOf(
                    Position(1, 2, 3),
                    Position(2, 3, 4),
                    Position(5, 6, 7),
                    Position(6, 7, 8),
                ),
                mutableSetOf(
                    Position(7, 8, 9),
                    Position(8, 9, 10),
                )
            )
        }
    }

//    @Nested
//    inner class GetNearestToPositionTest {
//        @Test
//        fun `get nearest to position`() {
//            val nearestToPosition = getNearestToPosition(
//                Position(1, 2, 3),
//                listOf(
//                    Position(1, 2, 3),
//                    Position(2, 3, 4)
//                ),
//            )
//            nearestToPosition.first shouldBe Position(2, 3, 4)
//        }
//    }
}