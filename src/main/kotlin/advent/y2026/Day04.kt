package advent.y2026

import advent.util.readAllLines

fun main() {
    val allLines = readAllLines("2026/day4_input.txt")
    val day04 = Day04(allLines)
    println("Part1: ${day04.getTotalNumberOfInstructions()}")
    println("Part2: ${day04.getTotalNumberOfInstructionsForBigBarCode()}")
}

class Day04(lines: List<String>) {

    private val barcodes = lines

    fun getTotalNumberOfInstructions() = barcodes.sumOf { getMinNumberOfInstructions(it) }

    fun getTotalNumberOfInstructionsForBigBarCode() = getMinNumberOfInstructions(barcodes.joinToString(""))

    private fun getMinNumberOfInstructions(bigBarcode: String): Int {
        for (patternSize in 1 until bigBarcode.length) {
            if (patternMatchBarcode(patternSize, bigBarcode)) return patternSize
        }
        return bigBarcode.length
    }

    private fun patternMatchBarcode(patternSize: Int, bigBarcode: String): Boolean {
        for (index in 0 until patternSize) {
            val allCharAtPatternPosition = getAllCharAtPatternPosition(bigBarcode, patternSize, index)
            val allTheSame = allCharAtPatternPosition.toSet().size <= 1
            if (!allTheSame) return false
        }
        return true
    }

    private fun getAllCharAtPatternPosition(barcode: String, patternSize: Int, index: Int): String =
        barcode
            .filterIndexed { position, _ ->
                position % patternSize == index
            }
            .filterNot { it == '?' }

}

