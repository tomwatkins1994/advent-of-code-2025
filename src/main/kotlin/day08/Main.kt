package day08

import java.io.File
import kotlin.math.pow
import kotlin.math.sqrt
import kotlin.system.measureTimeMillis

fun main() {
//    val p1answer = getPart1Answer(File("src/main/kotlin/day08/input.txt").readText(), 1000)
//    println("Part 1 answer: $p1answer")

    val p2answer = getPart2Answer(File("src/main/kotlin/day08/input.txt").readText())
    println("Answer: $p2answer")
}

// Part 1

fun getPart1Answer(input: String, numPairs: Int): Long {
    val positions = input.lines().map { getPositionFromLine(it) }
    val circuits = getCircuits(positions, numPairs)
    var answer = 1L
    circuits.sortedByDescending { it.size }.forEachIndexed { i, it ->
        if (i < 3) {
            answer *= it.size
        }
    }

    return answer
}

fun getCircuits(positions: List<Position>, numPairs: Int): List<Circuit> {
    val circuits = mutableListOf<Circuit>()
    val exclusionMap = HashMap<Position, MutableSet<Position>>()

    for (i in 1..numPairs) {
        val nearestPair = getNearestPair(positions, exclusionMap)
        if (nearestPair == null) break

        exclusionMap.getOrPut(nearestPair.first) { HashSet() }.add(nearestPair.second)
        exclusionMap.getOrPut(nearestPair.second) { HashSet() }.add(nearestPair.first)

        if (circuits.isEmpty()) {
            circuits.add(mutableSetOf(nearestPair.first, nearestPair.second))
        } else {
            val circuitToAddTo = circuits.find { circuit ->
                circuit.contains(nearestPair.first) || circuit.contains(nearestPair.second)
            }
            circuitToAddTo?.addAll(listOf(nearestPair.first, nearestPair.second))
                ?: circuits.add(mutableSetOf(nearestPair.first, nearestPair.second))
        }
    }

    for (position in positions) {
        if (circuits.find { it.contains(position) }.isNullOrEmpty()) {
            circuits.add(mutableSetOf(position))
        }
    }

    return combineCircuits(circuits)
}

// Part 2

fun getPart2Answer(input: String): Long {
    val positions = input.lines().map { getPositionFromLine(it) }
    val finalPair = getFinalPair(positions)

    val answer = finalPair.first.x.toLong() * finalPair.second.x.toLong()

    return answer
}

fun getFinalPair(positions: List<Position>): Pair<Position, Position> {
    var circuit = mutableSetOf<Position>()
    var circuits = mutableListOf<Circuit>()
    val pairs = mutableSetOf<Pair<Position, Position>>()
    val exclusionMap = HashMap<Position, MutableSet<Position>>()
    var count = 0

    while (circuit.size < positions.size) {
        val nearestPairMs = measureTimeMillis {
            val nearestPair = getNearestPair(positions, exclusionMap)
            if (nearestPair == null) break

            pairs.add(nearestPair)
            exclusionMap.getOrPut(nearestPair.first) { HashSet() }.add(nearestPair.second)
            exclusionMap.getOrPut(nearestPair.second) { HashSet() }.add(nearestPair.first)

            if (circuits.isEmpty()) {
                circuits.add(mutableSetOf(nearestPair.first, nearestPair.second))
            } else {
                val circuitToAddTo = circuits.find { circuit ->
                    circuit.contains(nearestPair.first) || circuit.contains(nearestPair.second)
                }
                circuitToAddTo?.addAll(listOf(nearestPair.first, nearestPair.second))
                    ?: circuits.add(mutableSetOf(nearestPair.first, nearestPair.second))
            }


        }
        println("Count: $count - Nearest Pair: ${nearestPairMs}ms")

        val combinedCircuitsMs = measureTimeMillis {
            circuits = combineCircuits(circuits).toMutableList()
            circuit = circuits[0]
        }
        println("Count: $count - Positions: ${circuit.size} - Combine Circuits: ${combinedCircuitsMs}ms")

        count++
    }

    return pairs.last()
}


// Shared code

data class Position(
    val x: Int,
    val y: Int,
    val z: Int
)

typealias Circuit = MutableSet<Position>

fun getPositionFromLine(line: String): Position {
    val values = line.split(",")
    return Position(
        x = values[0].toInt(),
        y = values[1].toInt(),
        z = values[2].toInt()
    )
}

fun getStraightLineDistanceBetweenPositions(from: Position, to: Position): Double {
    if (from == to) return 0.0

    return sqrt(
        (from.x - to.x).toDouble().pow(2.0)
                + (from.y - to.y).toDouble().pow(2.0)
                + (from.z - to.z).toDouble().pow(2.0)
    )
}

fun getNearestPair(
    positions: List<Position>,
    exclusionMap: HashMap<Position, MutableSet<Position>> = HashMap()
): Pair<Position, Position>? {
    var shortestDistance = Double.POSITIVE_INFINITY
    var nearestPair: Pair<Position, Position>? = null

    for (i in 0 until positions.size - 1) {
        val fromPosition = positions[i]
        for (j in i + 1 until positions.size) {
            val toPosition = positions[j]

            if (exclusionMap[fromPosition]?.contains(toPosition) == true) {
                continue
            }

            val distance = getStraightLineDistanceBetweenPositions(fromPosition, toPosition)
            if (distance < shortestDistance) {
                shortestDistance = distance
                nearestPair = fromPosition to toPosition
            }
        }
    }

    return nearestPair
}

fun combineCircuits(circuits: List<Circuit>): List<Circuit> {
    if (circuits.size == 1) return circuits

    val newCircuits = circuits.toMutableList()

    while (true) {
        var madeChanges = false
        for ((outerIndex, outer) in newCircuits.withIndex()) {
            for ((innerIndex, inner) in newCircuits.withIndex()) {
                if (innerIndex == outerIndex) continue
                if (inner.any { outer.contains(it) }) {
                    outer.addAll(inner)
                    inner.removeAll(inner)
                    madeChanges = true
                }
            }
        }
        if (!madeChanges) {
            break
        }
    }


    return newCircuits.filter { it.isNotEmpty() }
}
