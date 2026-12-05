package advent.y2026

import advent.util.readAllLines
import kotlin.math.floor

fun main() {
    val allLines = readAllLines("2026/day5_example.txt")
    val day05 = Day05(allLines)
    println("Part1: ${day05.getSumOfEveryReachableNumbers()}")
    println("Part2: ${day05.getSumOfEveryReachableNumbersNoLimit()}")
}

class Day05(lines: List<String>) {

    private var cache = mutableMapOf<Pair<String, Int>, Set<String>>()

    fun getSumOfEveryReachableNumbers(): Int {
        val everyReachableNumbers = getEveryReachableNumbers("0", mutableSetOf(), 0, 3)
        return everyReachableNumbers.sumOf { it.toInt() }
    }

    fun getSumOfEveryReachableNumbersNoLimit(): Long {
        cache = mutableMapOf()
        val everyReachableNumbers = getEveryReachableNumbers("0", mutableSetOf(), 0, 12)
        return everyReachableNumbers.sumOf { it.toLong() }
    }

    private fun getEveryReachableNumbers(
        initialValue: String,
        foundNumbers: Set<String>,
        buttonPressed: Int,
        buttonLimit: Int,
    ): Set<String> {
        if (foundNumbers.contains(initialValue)) return mutableSetOf()
        val fromCache = getFromCache(initialValue, buttonPressed)
        if (fromCache != null) {
            return fromCache
        }
        val newFoundNumbers = foundNumbers.toMutableSet()
        if (initialValue.length <= 4) {
            newFoundNumbers.add(initialValue)
            if (buttonPressed == buttonLimit) return newFoundNumbers
            val everyReachableNumbers = newFoundNumbers +
                    getEveryReachableNumbers(timesFive(initialValue), newFoundNumbers, buttonPressed + 1, buttonLimit) +
                    getEveryReachableNumbers(toOctal(initialValue), newFoundNumbers, buttonPressed + 1, buttonLimit) +
                    getEveryReachableNumbers(
                        appendSeven(initialValue),
                        newFoundNumbers,
                        buttonPressed + 1,
                        buttonLimit
                    ) +
                    getEveryReachableNumbers(
                        replaceZeroByNine(initialValue),
                        newFoundNumbers,
                        buttonPressed + 1,
                        buttonLimit
                    ) +
                    getEveryReachableNumbers(
                        removeLastChar(initialValue),
                        newFoundNumbers,
                        buttonPressed + 1,
                        buttonLimit
                    ) +
                    getEveryReachableNumbers(
                        appendEight(initialValue),
                        newFoundNumbers,
                        buttonPressed + 1,
                        buttonLimit
                    ) +
                    getEveryReachableNumbers(
                        replaceOneByNine(initialValue),
                        newFoundNumbers,
                        buttonPressed + 1,
                        buttonLimit
                    ) +
                    getEveryReachableNumbers(
                        dividedByThree(initialValue),
                        newFoundNumbers,
                        buttonPressed + 1,
                        buttonLimit
                    ) +
                    getEveryReachableNumbers(timesSix(initialValue), newFoundNumbers, buttonPressed + 1, buttonLimit)
            cache[initialValue to buttonPressed] = everyReachableNumbers
            return everyReachableNumbers
        }
        return emptySet()
    }

    private fun getFromCache(
        initialValue: String,
        buttonPressed: Int,
    ): Set<String>? {
        return cache[initialValue to buttonPressed]
    }

    fun appendNine(previousValue: String): String {
        if (previousValue == "0") return "9"
        return previousValue + "9"
    }

    fun appendSeven(previousValue: String): String {
        if (previousValue == "0") return "7"
        return previousValue + "7"
    }

    fun appendEight(previousValue: String): String {
        if (previousValue == "0") return "8"
        return previousValue + "8"
    }

    fun timesNine(previousValue: String): String {
        return (previousValue.toInt() * 9).toString()
    }

    fun timesSix(previousValue: String): String {
        return (previousValue.toInt() * 6).toString()
    }

    fun timesFive(previousValue: String): String {
        return (previousValue.toInt() * 5).toString()
    }

    fun dividedByTwo(previousValue: String): String {
        return floor(previousValue.toInt() / 2.0).toInt().toString()
    }

    fun dividedByThree(previousValue: String): String {
        return floor(previousValue.toInt() / 3.0).toInt().toString()
    }

    fun replaceOneByNine(previousValue: String): String {
        return (previousValue.replace('1', '9'))
    }

    fun replaceZeroByNine(previousValue: String): String {
        return (previousValue.replace('0', '9'))
    }

    fun toOctal(previousValue: String): String {
        return previousValue.toInt().toString(8)
    }

    fun removeLastChar(previousValue: String): String {
        if (previousValue.length == 1) return "0"
        return previousValue.substring(0, previousValue.length - 1)
    }


}
