package nl.daandvl.aoc.y2026

import nl.daandvl.aoc.Answer
import nl.daandvl.aoc.Solution
import nl.daandvl.aoc.SolutionRunner

fun main() = SolutionRunner.run(Day03())

private const val TREE = '#'
private const val GROUND = '.'

// Challenge: https://adventofcode.com/2026/day/3
class Day03 : Solution(year = 2026, day = 3) {

    data class TreeOffset(val dx: Int, val dy: Int)

    data class SquareCounts(val straight: Int = 0, val all: Int = 0)

    override fun solve(input: List<String>): Answer {
        var straight = 0L
        var all = 0L

        for ((y, row) in input.withIndex()) {
            for ((x, space) in row.withIndex()) {
                if (space == GROUND) continue
                val treeOffsets = findTreeOffsetsFrom(x, y, input)
                val squares = countSquares(x, y, input, treeOffsets)

                straight += squares.straight
                all += squares.all
            }
        }

        return Answer(part1 = straight, part2 = all)
    }

    fun findTreeOffsetsFrom(treeX: Int, treeY: Int, forest: List<String>): List<TreeOffset> {
        return forest.drop(treeY).flatMapIndexed { rowsBelow, row ->
            findTreeDistancesRightOf(treeX, row).map { TreeOffset(dx = it, dy = rowsBelow) }
        }
    }

    fun findTreeDistancesRightOf(treeX: Int, row: String): List<Int> {
        return row
            .mapIndexedNotNull { column, cell -> column.takeIf { cell == TREE } }
            .filter { it > treeX }
            .map { it - treeX }
    }

    fun countSquares(treeX: Int, treeY: Int, forest: List<String>, treeOffsets: List<TreeOffset>): SquareCounts {
        val squares = treeOffsets.filter { (dx, dy) ->
            checkLocationForTree(treeX + dx, treeY + dy, forest)
                    && checkLocationForTree(treeX + dx - dy, treeY + dy + dx, forest)
                    && checkLocationForTree(treeX - dy, treeY + dx, forest)
        }

        return SquareCounts(
            straight = squares.count { it.dy == 0 },
            all = squares.size,
        )
    }

    fun checkLocationForTree(x: Int, y: Int, forest: List<String>): Boolean {
        val row = forest.getOrNull(y) ?: return false
        return row.getOrNull(x) == TREE
    }

}
