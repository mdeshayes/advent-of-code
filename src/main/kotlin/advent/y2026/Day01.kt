package advent.y2026

import advent.util.readAllLines

fun main() {
    val allLines = readAllLines("2026/day1_input.txt")
    val day01 = Day01(allLines)
    println("Part1: ${day01.getResult()}")
    println("Part2: ${day01.getResult2()}")
}

class Day01(lines: List<String>) {

    private val ids = lines.map {
        it.toLong()
    }

    fun getResult(): Long = ids
        .map { it to count(it) }
        .toSet()
        .sortedByDescending { it.second }
        .take(3)
        .map { it.first }
        .reduce { acc, id -> acc * id }

    fun getResult2(): Long = ids
        .map { it to count(it) }
        .toSet()
        .sortedBy { it.second }
        .take(3)
        .map { it.first }
        .reduce { acc, id -> acc * id }

    private fun count(lng: Long): Int = ids.count { id -> id == lng }

}

