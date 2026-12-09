package advent.y2026

import advent.util.readAllLines
import kotlin.collections.mutableListOf

fun main() {
    val allLines = readAllLines("2026/day8_input.txt")
    val day08 = Day08(allLines)
    println("Part1: ${day08.findPassword()}")
    println("Part2: ${day08.findBigPassword()}")
}

class Day08(lines: List<String>) {

    val seed = lines[0].split(" ")[1]
    val passwordStart = lines[1].split(" ")[2].toInt()
    val bigPasswordStart = lines[1].split(" ")[2].toInt()
    val passwordLength = lines[2].split(" ")[2].toInt()

    fun findBigPassword(): String {
        for (i in passwordStart until 10000) {
            println(findPassword(10000))
        }
        return ""
    }

    fun findPassword(passwordStart: Int = this.passwordStart): String {
        var password = seed;
        var i = 0
        while (password.length < passwordLength + passwordStart) {
            i++
            password += password.substring(i - 1, 2 * i - 1).reversed()
        }
        return password.substring(passwordStart - 1, passwordStart + passwordLength - 1)
    }

}
