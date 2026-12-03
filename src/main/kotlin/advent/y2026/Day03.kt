package advent.y2026

import advent.util.Map2d
import advent.util.Map2d.Direction
import advent.util.plus
import advent.util.readAllLines

fun main() {
    val allLines = readAllLines("2026/day3_input.txt")
    val day03 = Day03(allLines)
    println("Part1: ${day03.getNumberOfSquares()}")
    println("Part2: ${day03.getNumberOfSquaresCountingRotatedOnes()}")
}

class Day03(lines: List<String>) {

    private val forest = Map2d<Boolean>(lines) { it == '#' }

    fun getNumberOfSquares(): Int {
        val trees = forest.filter { it.second }
        var squares = 0
        trees.forEach { tree ->
            val sameLineTrees = getAllTreesOnTheSameLine(tree)
            sameLineTrees.forEach {
                val distance = it.first.first - tree.first.first
                if (isSquare(tree, distance)) {
                    squares++
                }
            }
        }
        return squares
    }

    fun getNumberOfSquaresCountingRotatedOnes(): Int {
        val trees = getAllTreesCoordinates()
        val squares = mutableSetOf<List<Pair<Int, Int>>>()
        trees.forEach { firstTree ->
            val otherTrees = trees.filter { it != firstTree }
            otherTrees.forEach { secondTree ->
                val xDistance = secondTree.first - firstTree.first
                val yDistance = secondTree.second - firstTree.second
                val thirdTree = Direction(-yDistance, xDistance) + secondTree
                if (!isATree(thirdTree)) return@forEach
                val fourthTree = Direction(-xDistance, -yDistance) + thirdTree
                if (!isATree(fourthTree)) return@forEach
                val square =
                    listOf(firstTree, secondTree, thirdTree, fourthTree)
                        .sortedBy { "" + it.first + "." + it.second }
                squares.add(square)
            }
        }
        return squares.size
    }

    private fun getAllTreesCoordinates(): List<Pair<Int, Int>> = forest.filter { it.second }.map { it.first }

    private fun getAllTreesOnTheSameLine(tree: Pair<Pair<Int, Int>, Boolean>) =
        forest.filter { it.second }.filter { it != tree && isOnTheSameLine(tree.first, it.first) }

    private fun isSquare(tree: Pair<Pair<Int, Int>, Boolean>, distance: Int): Boolean {
        val coordinateTopLeft = tree.first
        val coordinateTopRight = (Direction(distance, 0) + coordinateTopLeft)
        if (!isATree(coordinateTopRight)) return false
        val coordinateBottomLeft = Direction(0, distance) + coordinateTopLeft
        if (!isATree(coordinateBottomLeft)) return false
        val coordinateBottomRight = Direction(distance, distance) + coordinateTopLeft
        return isATree(coordinateBottomRight)
    }

    private fun isATree(coordinateTopRight: Pair<Int, Int>): Boolean = (forest.getOrNull(coordinateTopRight) ?: false)

    private fun isOnTheSameLine(
        coordinateFirstTree: Pair<Int, Int>, coordinateSecondTree: Pair<Int, Int>,
    ): Boolean =
        coordinateFirstTree.second == coordinateSecondTree.second && coordinateFirstTree.first < coordinateSecondTree.first

}

