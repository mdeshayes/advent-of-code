package advent.y2026

import advent.util.readAllLines
import kotlin.collections.mutableListOf

fun main() {
    val allLines = readAllLines("2026/day8_input.txt")
    val day08 = Day08(allLines)
    //println("Part1: ${day08.findPassword()}")
    println("Part2: ${day08.findBigPassword()}")
}

class Day08(lines: List<String>) {

    val seed = lines[0].split(" ")[1]
    val passwordStart = lines[1].split(" ")[2].toInt()
    val bigPasswordStart = lines[1].split(" ")[2].toInt()
    val passwordLength = lines[2].split(" ")[2].toInt()

    fun findBigPassword(): String {
        val alreadyFoundPasswords = mutableSetOf<String>()
        for (i in 1..200000L) {
            val password = findPassword(i)
            if (alreadyFoundPasswords.contains(password)) {
//                println("$password found again at $i")
            } else {
                alreadyFoundPasswords.add(password)
            }
            if (i % 10000L == 0L) {
                println("" + i + " -> " + alreadyFoundPasswords.size)
            }
        }
        return "" + alreadyFoundPasswords.size
    }

    fun findPassword(passwordStart: Long = this.passwordStart.toLong()): String {
        var password = seed;
        var i = 0
        while (password.length < passwordLength + passwordStart) {
            i++
            password += password.substring(i - 1, 2 * i - 1).reversed()
        }
        return password.substring((passwordStart - 1).toInt(), (passwordStart + passwordLength - 1).toInt())
    }

}
