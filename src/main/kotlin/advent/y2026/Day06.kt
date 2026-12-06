package advent.y2026

import advent.util.readAllLines

fun main() {
    val allLines = readAllLines("2026/day6_input.txt")
    val day06 = Day06(allLines)
    println("Part1: ${day06.getMiddleId()}")
    println("Part2: ${day06.get2026Coordinate()}")
}

class Day06(lines: List<String>) {

    val wires = lines
        .map { it.split("-")[0] to it.split("-")[1].split(",").toList() }
        .flatMap { pair -> pair.second.map { pair.first to it } }

    fun getMiddleId(): String {
        val currentWires = wires.toMutableList()
        val allIds = getAllIds()
        while (true) {
            if (allIds.size == 1) return allIds.single()
            val allIdsWithTheirConnections = getAllIdsWithTheirConnections(allIds, currentWires)
            val idsWithAtMost3Connection = allIdsWithTheirConnections.filterValues { it.size <= 3 }.map { it.key }
            allIds.removeAll(idsWithAtMost3Connection)
            currentWires.removeIf { idsWithAtMost3Connection.contains(it.first) || idsWithAtMost3Connection.contains(it.second) }
        }
    }

    private fun getAllIdsWithTheirConnections(
        allIds: MutableList<String>,
        currentWires: MutableList<Pair<String, String>>,
    ) = allIds.associateWith { id ->
        currentWires.filter { it.first == id || it.second == id }
            .flatMap { setOf(it.first, it.second).filterNot { a -> a == id } }
    }

    private fun getAllIds(): MutableList<String> = wires.flatMap { listOf(it.first, it.second) }.toSet().toMutableList()

    fun get2026Coordinate(): Pair<Int, Int> {
        for (cornerToStart in 0..3) {
            for (bottomToStart in 0..1) {
                val coordinates2026 = get2026Coordinate(cornerToStart, bottomToStart)
                if (coordinates2026 != null) return coordinates2026
            }
        }
        throw Exception("Coordinates 2026 not found")
    }

    private fun get2026Coordinate(cornerToStartWith: Int, bottomToStartWith: Int): Pair<Int, Int>? {
        val allIds = getAllIds()
        val currentWires = wires.toMutableList()
        var allIdsWithTheirConnections = getAllIdsWithTheirConnections(allIds, currentWires)
        val corners = allIdsWithTheirConnections.filterValues { it.size == 2 }.map { it.key }
        val coordinates = mutableMapOf<String, Pair<Int, Int>>()
        var initialX = 0
        var initialY = 0
        var firstCorner = corners[cornerToStartWith]
        val twoFirstNodes = allIdsWithTheirConnections[firstCorner]!!
        var rightNode = twoFirstNodes[1 - bottomToStartWith]
        var bottomNode = twoFirstNodes[bottomToStartWith]
        discoverEdges(
            coordinates,
            firstCorner,
            initialX,
            initialY,
            allIdsWithTheirConnections,
            allIds,
            currentWires,
            rightNode,
            bottomNode
        )
        while (coordinates["1"] == null || coordinates["2"] == null || coordinates["3"] == null || coordinates["2026"] == null) {
            firstCorner =
                allIdsWithTheirConnections[rightNode]!!.single { allIdsWithTheirConnections[it]!!.size == 4 }
            rightNode =
                allIdsWithTheirConnections[coordinates.filterValues { it == initialX + 2 to initialY }.keys.first()]!!.single { allIdsWithTheirConnections[it]!!.size == 4 }
            bottomNode =
                allIdsWithTheirConnections[coordinates.filterValues { it == initialX to initialY + 2 }.keys.first()]!!.single { allIdsWithTheirConnections[it]!!.size == 4 }
            allIdsWithTheirConnections = getAllIdsWithTheirConnections(allIds, currentWires)
            initialX++
            initialY++
            discoverEdges(
                coordinates,
                firstCorner,
                initialX,
                initialY,
                allIdsWithTheirConnections,
                allIds,
                currentWires,
                rightNode,
                bottomNode
            )
        }
        val coordinates2026 = coordinates["2026"]!!
        val coordinate1 = coordinates["1"]!!
        val coordinate2 = coordinates["2"]!!
        val coordinate3 = coordinates["3"]!!
        val deltaX = coordinate1.first - 47
        val deltaY = coordinate1.second - 30
        if (coordinate1.first - coordinate2.first == 18 && coordinate3.first - coordinate2.first == 27 && coordinate2.second - coordinate1.second == 29 && coordinate3.second - coordinate1.second == 5) {
            return coordinates2026.first - deltaX to coordinates2026.second - deltaY
        }
        return null
    }

    private fun discoverEdges(
        coordinates: MutableMap<String, Pair<Int, Int>>,
        firstCornerId: String,
        initialX: Int,
        initialY: Int,
        allIdsWithTheirConnections: Map<String, List<String>>,
        allIds: MutableList<String>,
        remainingWires: MutableList<Pair<String, String>>,
        rightNodeId: String,
        bottomNodeId: String,
    ) {
        val corners = allIdsWithTheirConnections.filterValues { it.size == 2 }.map { it.key }
        coordinates[firstCornerId] = initialX to initialY
        coordinates[rightNodeId] = coordinates[firstCornerId]!!.first + 1 to coordinates[firstCornerId]!!.second
        coordinates[bottomNodeId] = coordinates[firstCornerId]!!.first to coordinates[firstCornerId]!!.second + 1
        val topRightCorner = discoverEdge(
            initialNode = rightNodeId,
            allIdsWithTheirConnections = allIdsWithTheirConnections,
            coordinates = coordinates,
            corners = corners,
            deltaX = 1,
            deltaY = 0
        )!!
        val bottomRightCorner = discoverEdge(
            initialNode = topRightCorner,
            allIdsWithTheirConnections = allIdsWithTheirConnections,
            coordinates = coordinates,
            corners = corners,
            deltaX = 0,
            deltaY = 1
        )!!
        val bottomLeftCorner = discoverEdge(
            initialNode = bottomRightCorner,
            allIdsWithTheirConnections = allIdsWithTheirConnections,
            coordinates = coordinates,
            corners = corners,
            deltaX = -1,
            deltaY = 0
        )!!
        discoverEdge(
            initialNode = bottomLeftCorner,
            allIdsWithTheirConnections = allIdsWithTheirConnections,
            coordinates = coordinates,
            corners = corners,
            deltaX = 0,
            deltaY = -1
        )
        removeAlreadyFoundNodes(allIds, coordinates, remainingWires)
    }

    private fun removeAlreadyFoundNodes(
        allIds: MutableList<String>,
        coordinates: MutableMap<String, Pair<Int, Int>>,
        remainingWires: MutableList<Pair<String, String>>,
    ) {
        allIds.removeAll(coordinates.keys)
        remainingWires.removeIf { coordinates[it.first] != null || coordinates[it.second] != null }
    }

    private fun discoverEdge(
        initialNode: String,
        allIdsWithTheirConnections: Map<String, List<String>>,
        coordinates: MutableMap<String, Pair<Int, Int>>,
        corners: List<String>,
        deltaX: Int,
        deltaY: Int,
    ): String? {
        var currentNode = initialNode
        while (true) {
            val nextNodeCandidates =
                allIdsWithTheirConnections[currentNode]!!.filter { allIdsWithTheirConnections[it]!!.size == 3 && coordinates[it] == null }
            if (nextNodeCandidates.size > 1) throw Exception()
            if (nextNodeCandidates.isEmpty()) break
            coordinates[nextNodeCandidates.single()] =
                coordinates[currentNode]!!.first + deltaX to coordinates[currentNode]!!.second + deltaY
            currentNode = nextNodeCandidates.first()
        }
        val finalCorner = corners.singleOrNull { allIdsWithTheirConnections[it]!!.contains(currentNode) }
        if (finalCorner != null) {
            coordinates[finalCorner] =
                coordinates[currentNode]!!.first + deltaX to coordinates[currentNode]!!.second + deltaY
            return finalCorner
        } 
        return null
    }
}
