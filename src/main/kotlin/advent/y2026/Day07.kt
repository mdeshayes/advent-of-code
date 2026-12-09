package advent.y2026

import advent.util.readAllLines
import advent.y2026.Day07.Instruction.Coordinate
import com.badlogic.gdx.backends.lwjgl.LwjglApplication
import com.badlogic.gdx.backends.lwjgl.LwjglApplicationConfiguration

fun main() {
    val allLines = readAllLines("2026/day7_example.txt")
    val day07 = Day07(allLines)
    println("Part1: ${day07.findShovel()}")
//    println("Part2: ${day07.findX()}")
}

class Day07(lines: List<String>) {

    fun startVisualMode() {
        val config = LwjglApplicationConfiguration().apply {
            LwjglApplicationConfiguration.getDesktopDisplayMode()
            width = 2000
            height = 1200
            fullscreen = false
            resizable = false
        }
        config.title = "Day 07"
        LwjglApplication(Day07Application(this), config);
    }

    var instructions: MutableList<Instruction> = lines.flatMap { toInstructions(it) }.toMutableList()

    private fun toInstructions(line: String): List<Instruction> {
        val tokens = line.split(" ")
        val name = tokens[0]
        if (line.contains("between")) {
            val firstPoint = tokens[3]
            val secondPoint = tokens[5]
            val betweenInstruction = BetweenInstruction(firstPoint, name, secondPoint)
            val outsideInstruction1 = OutsideInstruction(secondPoint, name, firstPoint)
            val outsideInstruction2 = OutsideInstruction(firstPoint, name, secondPoint)
            return listOf(betweenInstruction, outsideInstruction1, outsideInstruction2)
        } else if (line.contains("from")) {
            val delta = tokens[2]
            val otherPoint = tokens[4]
            val deltaX = delta.split(",")[0].toInt()
            val deltaY = delta.split(",")[1].toInt()
            val relativeTo1 = RelativeToInstruction(name, otherPoint, deltaX, deltaY)
            val relativeTo2 = RelativeToInstruction(otherPoint, name, -deltaX, -deltaY)
            return listOf(relativeTo1, relativeTo2)
        } else {
            val coordinate = tokens[3]
            val instruction = DirectCoordinate(name, coordinate.split(",")[0].toInt(), coordinate.split(",")[1].toInt())
            return listOf(instruction)
        }
    }

    init {
       /* val allBetweenInstructions = instructions.filterIsInstance<BetweenInstruction>().toSet()

        allBetweenInstructions.forEach { betweenInstruction ->

            val allRelativeToInstructionsSecondPoint = instructions.filterIsInstance<RelativeToInstruction>()
                .filter { it.name == betweenInstruction.name && it.otherPoint == betweenInstruction.secondPoint }

            allRelativeToInstructionsSecondPoint.forEach { relativeToInstruction ->
                instructions.add(
                    RelativeToInstruction(
                        relativeToInstruction.name,
                        betweenInstruction.firstPoint,
                        -relativeToInstruction.deltaX,
                        -relativeToInstruction.deltaY
                    )
                )
            }

            val allRelativeToInstructionsFirstPoint = instructions.filterIsInstance<RelativeToInstruction>()
                .filter { it.name == betweenInstruction.name && it.otherPoint == betweenInstruction.firstPoint }

            allRelativeToInstructionsFirstPoint.forEach { relativeToInstruction ->
                instructions.add(
                    RelativeToInstruction(
                        relativeToInstruction.name,
                        betweenInstruction.secondPoint,
                        -relativeToInstruction.deltaX,
                        -relativeToInstruction.deltaY
                    )
                )
            }
        }
*/
        instructions.forEach { println(it) }
    }

    fun findShovel(): Pair<Int, Int> {
        val name = "SHOVEL"
        val (x, y) = find(name)
        return x to y
    }

    fun findX(): Pair<Int, Int> {
        var name = "X"
        /*val similarVariables = findSimilarVariables()
        val allVariables = similarVariables.flatten().toSet()
        val variablesWithTheirEquivalent =
            allVariables.associateWith { variable ->
                similarVariables.filter { it.contains(variable) }.flatten().toSet()
            }
        val variablesToReplace = variablesWithTheirEquivalent.filter { it.value.size > 1 }
            .map { (variable, variables) -> variable to variables.filter { it != variable } }.toMap().toMutableMap()
        val alreadyReplaced = mutableSetOf<String>()
        variablesToReplace.forEach { (variable, variablesToRemove) ->
            if (variablesToRemove.contains("X")) name = variable
            if (!alreadyReplaced.contains(variable)) {
                instructions.forEach { instruction ->
                    instruction.replace(variablesToRemove, variable)
                }
                alreadyReplaced.addAll(variablesToRemove)
            }
        }*/
//        startVisualMode()
        val (x, y) = find(name)
        return x to y
    }

    private fun findSimilarVariables(): Set<Set<String>> {
        return instructions.map { instruction ->
            when (instruction) {
                is DirectCoordinate -> findSimilarVariables(instruction)
                is RelativeToInstruction -> findSimilarVariables(instruction)
                is BetweenInstruction -> findSimilarVariables(instruction)
                is OutsideInstruction -> findSimilarVariables(instruction)
                else -> throw IllegalArgumentException("Unknown instruction type: ${instruction.javaClass}")
            }
        }.filterNot { it.isEmpty() }.toSet()
    }

    private fun findSimilarVariables(instruction: RelativeToInstruction): Set<String> {
        val similarVariables = instructions
            .filter { instruction != it && it is RelativeToInstruction && it.otherPoint == instruction.otherPoint && it.deltaX == instruction.deltaX && it.deltaY == instruction.deltaY }
            .map { it.name }
            .toMutableSet()
        if (similarVariables.isNotEmpty()) {
            similarVariables.add(instruction.name)
            return similarVariables
        } else {
            return emptySet()
        }
    }

    private fun findSimilarVariables(instruction: BetweenInstruction): Set<String> {
        val similarVariables = instructions
            .filter { instruction != it && it is BetweenInstruction && it.firstPoint == instruction.firstPoint && it.secondPoint == instruction.secondPoint }
            .map { it.name }
            .toMutableSet()
        if (similarVariables.isNotEmpty()) {
            similarVariables.add(instruction.name)
            return similarVariables
        } else {
            return emptySet()
        }
    }

    private fun findSimilarVariables(instruction: OutsideInstruction): Set<String> {
        val similarVariables = instructions
            .filter { instruction != it && it is OutsideInstruction && it.firstPoint == instruction.firstPoint && it.secondPoint == instruction.secondPoint }
            .map { it.name }
            .toMutableSet()
        if (similarVariables.isNotEmpty()) {
            similarVariables.add(instruction.name)
            return similarVariables
        } else {
            return emptySet()
        }
    }

    private fun findSimilarVariables(instruction: DirectCoordinate): Set<String> {
        val similarVariables = instructions
            .filter { instruction != it && it is DirectCoordinate && it.x == instruction.x && it.y == instruction.y }
            .map { it.name }
            .toMutableSet()
        if (similarVariables.isNotEmpty()) {
            similarVariables.add(instruction.name)
            return similarVariables
        } else {
            return emptySet()
        }
    }

    private fun find(name: String): Coordinate {

        val exploredNodes = findDependencies(name)
//        instructions = instructions.filter { exploredNodes.map { n -> n.first }.contains(it.name) }.toMutableList()
        while (getCoordinateOrNull(name) == null) {
            val unresolvedCoordinates = instructions.filter { it.coordinates == null }
            val solvedCoordinates = instructions.filter { it.coordinates != null }
            println("unresolved coordinates: ${unresolvedCoordinates.size}")
//            println("solved coordinates: ${solvedCoordinates.size}")
            val previousUnresolvedCoordinatesNumber = unresolvedCoordinates.size
            unresolvedCoordinates.forEach { instruction ->
                if (instructions.any { it.name == instruction.name && it.coordinates != null }) {
                    val alreadyFoundCoordinates =
                        instructions.first { it.name == instruction.name && it.coordinates != null }.coordinates
                    instructions.filter { it.name == instruction.name && it.coordinates != null }
                        .forEach { it.coordinates = alreadyFoundCoordinates }
                }
                when (instruction) {
                    is BetweenInstruction -> solveBetweenInstructionIfPossible(instruction)
                    is DirectCoordinate -> solveDirectCoordinateInstructionIfPossible(instruction)
                    is RelativeToInstruction -> solveRelativeToInstructionIfPossible(instruction)
                    is OutsideInstruction -> solveOutsideInstructionIfPossible(instruction)
                }
            }
//            if (previousUnresolvedCoordinatesNumber == instructions.filter { it.coordinates == null }.size) {
//                val minX = instructions.filter { it.coordinates != null }.minOf { it.coordinates!!.x }
//                val minY = instructions.filter { it.coordinates != null }.minOf { it.coordinates!!.y }
//                val maxX = instructions.filter { it.coordinates != null }.maxOf { it.coordinates!!.x }
//                val maxY = instructions.filter { it.coordinates != null }.maxOf { it.coordinates!!.y }
//                val randomX = Random.nextInt(maxX - minX) + minX
//                val randomY = Random.nextInt(maxY - minY) + minY
//                instructions.first { it.coordinates == null }.coordinates = Coordinate(randomX, randomY)
//            }
        }
        return getCoordinateOrNull(name)!!
    }

    fun findDependencies(name: String): MutableSet<Pair<String, Int>> {
        val exploredNodes = mutableSetOf<Pair<String, Int>>()
        val toExploreNodes = mutableListOf(name to 0)
        while (toExploreNodes.isNotEmpty()) {
            val (nodeToExplore, depth) = toExploreNodes.removeFirst()
            if (exploredNodes.map { it.first }.contains(nodeToExplore)) {
//                println("$nodeToExplore already explored at depth ${exploredNodes.single { it.first == nodeToExplore }.second} (current depth=$depth)")
                continue
            }
            val newNodesToExplore =
                instructions.filter { it.name == nodeToExplore }.flatMap { it.getVariables() }
                    .filterNot { exploredNodes.map { node -> node.first }.contains(it) }.toSet()
            toExploreNodes.addAll(newNodesToExplore.map { it to depth + 1 })
            exploredNodes.add(nodeToExplore to depth)
            /* println("nodeToExplore=$nodeToExplore")
             println("nodeToExplore=$depth")
             println("explored=$exploredNodes")
             println("newNodesToExplore=$newNodesToExplore")
             println("toExploreNodes=$toExploreNodes")
             println("----")*/
        }
        return exploredNodes
    }

    private fun solveBetweenInstructionIfPossible(instruction: BetweenInstruction) {
        val firstPointCoordinates = getCoordinateOrNull(instruction.firstPoint)
        if (firstPointCoordinates != null) {
            val secondPointCoordinate = getCoordinateOrNull(instruction.secondPoint)
            if (secondPointCoordinate != null) {
                val x = (firstPointCoordinates.x + secondPointCoordinate.x) / 2
                val y = (firstPointCoordinates.y + secondPointCoordinate.y) / 2
                instruction.coordinates = Coordinate(x, y)
            }
        }
    }

    private fun solveDirectCoordinateInstructionIfPossible(instruction: DirectCoordinate) {
        instruction.coordinates = Coordinate(instruction.x, instruction.y)
    }

    private fun solveOutsideInstructionIfPossible(instruction: OutsideInstruction) {
        val middlePointCoordinate = getCoordinateOrNull(instruction.firstPoint)
        if (middlePointCoordinate != null) {
            val otherPointCoordinate = getCoordinateOrNull(instruction.secondPoint)
            if (otherPointCoordinate != null) {
                val x = 2 * middlePointCoordinate.x - otherPointCoordinate.x
                val y = 2 * middlePointCoordinate.y - otherPointCoordinate.y
                instruction.coordinates = Coordinate(x, y)
            }
        }
    }

    private fun solveRelativeToInstructionIfPossible(instruction: RelativeToInstruction) {
        val otherPointCoordinate = getCoordinateOrNull(instruction.otherPoint)
        if (otherPointCoordinate != null) {
            val x = otherPointCoordinate.x + instruction.deltaX
            val y = otherPointCoordinate.y + instruction.deltaY
            instruction.coordinates = Coordinate(x, y)
        }
    }


    private fun getCoordinateOrNull(name: String): Coordinate? =
        getInstructions(name).firstOrNull { it.coordinates != null }?.coordinates

    private fun getInstructions(name: String): List<Instruction> = instructions.filter { it.name == name }


    abstract class Instruction(var name: String) {
        abstract fun replace(variablesToRemove: List<String>, variable: String)
        abstract fun getVariables(): List<String>

        fun getMissingVariables(instructions: List<Instruction>): List<String> {
            val variables = getVariables()
            return variables.filterNot { v -> instructions.any { it.name == v && it.coordinates != null } }
        }

        data class Coordinate(val x: Int, val y: Int)

        var coordinates: Coordinate? = null
    }

    class DirectCoordinate(name: String, val x: Int, val y: Int) : Instruction(name) {
        override fun replace(variablesToRemove: List<String>, variable: String) {
            if (variablesToRemove.contains(name)) name = variable
        }

        override fun getVariables(): List<String> = emptyList()

        override fun toString(): String {
            return "DirectCoordinate(name=$name, x=$x, y=$y)"
        }

    }

    class RelativeToInstruction(name: String, var otherPoint: String, val deltaX: Int, val deltaY: Int) :
        Instruction(name) {
        override fun replace(variablesToRemove: List<String>, variable: String) {
            if (variablesToRemove.contains(name)) name = variable
            if (variablesToRemove.contains(otherPoint)) otherPoint = variable
        }

        override fun getVariables() = listOf(otherPoint)

        override fun toString(): String {
            return "RelativeToInstruction(name=$name, otherPoint=$otherPoint, deltaX=$deltaX, deltaY=$deltaY)"
        }

    }

    class BetweenInstruction(var firstPoint: String, name: String, var secondPoint: String) : Instruction(name) {
        override fun replace(variablesToRemove: List<String>, variable: String) {
            if (variablesToRemove.contains(name)) name = variable
            if (variablesToRemove.contains(firstPoint)) firstPoint = variable
            if (variablesToRemove.contains(secondPoint)) secondPoint = variable
        }

        override fun getVariables() = listOf(firstPoint, secondPoint)

        override fun toString(): String {
            return "BetweenInstruction(name=$name, firstPoint=$firstPoint, secondPoint=$secondPoint)"
        }
    }

    class OutsideInstruction(name: String, var firstPoint: String, var secondPoint: String) : Instruction(name) {
        override fun replace(variablesToRemove: List<String>, variable: String) {
            if (variablesToRemove.contains(name)) name = variable
            if (variablesToRemove.contains(firstPoint)) firstPoint = variable
            if (variablesToRemove.contains(secondPoint)) secondPoint = variable
        }

        override fun getVariables() = listOf(firstPoint, secondPoint)

        override fun toString(): String {
            return "OutsideInstruction(name=$name, firstPoint=$firstPoint, secondPoint=$secondPoint)"
        }
    }
}


