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
    private val cache = mutableMapOf<String, Int>()

    fun getTotalNumberOfInstructions(): Int {
        var total = 0
        barcodes.forEach { barcode ->
            total += if (cache.containsKey(barcode)) {
                cache[barcode]!!
            } else {
                val count = countInstructionsRecursive(barcode)
                cache[barcode] = count
                count
            }
        }
        return total
    }

    private fun countInstructionsRecursive(barcode: String): Int {
        if (!barcode.contains('?')) return countInstructions(barcode)
        return minOf(
            countInstructionsRecursive(barcode.replaceFirst('?', 'r')),
            countInstructionsRecursive(barcode.replaceFirst('?', 'o')),
            countInstructionsRecursive(barcode.replaceFirst('?', 'y')),
            countInstructionsRecursive(barcode.replaceFirst('?', 'g')),
            countInstructionsRecursive(barcode.replaceFirst('?', 'b')),
            countInstructionsRecursive(barcode.replaceFirst('?', 'v')),
        )
    }

    fun countInstructions(barcode: String): Int {
        for (nbInstructions in barcode.indices) {
            val subBarcode = barcode.substring(0, nbInstructions + 1)
            val repeat = barcode.length / subBarcode.length
            val rest = barcode.length % subBarcode.length
            if (subBarcode.repeat(repeat) + subBarcode.substring(0, rest) == barcode) return subBarcode.length
        }
        return barcode.length
    }

    fun getTotalNumberOfInstructionsForBigBarCode(): Int {
        return getMinNumberOfInstructions(barcodes.joinToString(""))
    }

    private fun getMinNumberOfInstructions(bigBarcode: String): Int {
        for (subBarcodeSize in 1 until bigBarcode.length) {
            val subBarcode = bigBarcode.substring(0, subBarcodeSize)
            val repeat = bigBarcode.length / subBarcode.length
            val rest = bigBarcode.length % subBarcode.length
            val candidate = subBarcode.repeat(repeat) + subBarcode.substring(0, rest)
            if (compareStringWithHoles(bigBarcode, candidate)) return subBarcodeSize
        }
        return bigBarcode.length
    }

    private fun compareStringWithHoles(bigBarcode: String, candidate: String): Boolean {
        bigBarcode.forEachIndexed { index, color ->
            if (color != '?' && candidate[index] != '?' && candidate[index] != bigBarcode[index]) {
                return false
            }
        }
        return true
    }

}

