package advent.y2026

import advent.util.readAllLines

fun main() {
    val allLines = readAllLines("2026/day2_input.txt")
    val day02 = Day02(allLines)
    println("Part1: ${day02.getTravelDistance()}")
    println("Part2: ${day02.getMaximumTravelDistance()}")
}

val waypoints = mapOf(
    'r' to 0,
    'o' to 1,
    'y' to 2,
    'g' to 3,
    'b' to 4,
    'v' to 5
)


class Day02(lines: List<String>) {

    private val robotProgram = lines.first().asSequence().map { waypoints[it]!! }.toList()

    fun getTravelDistance() = getTravelDistance(robotProgram)

    private fun getTravelDistance(program: List<Int>): Int {
        return program.mapIndexed { index, instruction ->
            if (index == 0) {
                if (instruction == 0) return@mapIndexed 6
                else return@mapIndexed instruction
            }
            val previousInstruction = program[index - 1]
            val distance = getDistance(previousInstruction, instruction)
            distance
        }.sum()
    }

    fun getMaximumTravelDistance(): Int {
        val program = "r".repeat(robotProgram.count { it == 0 }) +
                "v".repeat(robotProgram.count { it == 5 }) +
                "b".repeat(robotProgram.count { it == 4 }) +
                "g".repeat(robotProgram.count { it == 3 }) +
                "y".repeat(robotProgram.count { it == 2 }) +
                "o".repeat(robotProgram.count { it == 1 })
        return Day02(listOf(program)).getTravelDistance()
    }

    private fun getDistance(previousInstruction: Int, instruction: Int): Int {
        return if ((instruction - previousInstruction) > 0) {
            instruction - previousInstruction
        } else {
            instruction - previousInstruction + 6
        }
    }


}

