package advent.y2026

import advent.util.readAllLines

fun main() {
    val allLines = readAllLines("2026/day1_input.txt")
    val day01 = Day01(allLines)
    println("Part1: ${day01.getResult()}")
    println("Part2: ${day01.getResult2()}")
}

class Day01(lines: List<String>) {
    fun getResult(): Long {
        val idsAndCount = ids.map { it to ids.count { id -> it == id } }.toMutableList()
        val first = idsAndCount.maxBy { it.second }
        println("First $first")
        idsAndCount.removeAll { it == first }
        val second = idsAndCount.maxBy { it.second }
        idsAndCount.removeAll { it == second }
        println("Second $second")
        val third = idsAndCount.maxBy { it.second }
        println("Third $third")
        return (first.first * second.first * third.first).toLong()
    }

    fun getResult2(): Long {
        val idsAndCount = ids.map { it to ids.count { id -> it == id } }.toMutableList()
        val first = idsAndCount.minBy { it.second }
        println("First $first")
        idsAndCount.removeAll { it == first }
        val second = idsAndCount.minBy { it.second }
        idsAndCount.removeAll { it == second }
        println("Second $second")
        val third = idsAndCount.minBy { it.second }
        println("Third $third")
        return (first.first * second.first * third.first).toLong()
    }

    private val ids = lines.map {
        it.toInt()
    }


}

