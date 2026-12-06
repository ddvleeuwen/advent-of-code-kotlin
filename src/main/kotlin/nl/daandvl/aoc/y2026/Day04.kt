package nl.daandvl.aoc.y2026

import nl.daandvl.aoc.Answer
import nl.daandvl.aoc.Solution
import nl.daandvl.aoc.SolutionRunner

fun main() = SolutionRunner.run(Day04())

private const val UNKNOWN = '?'

// Challenge: https://adventofcode.com/2026/day/4
class Day04 : Solution(year = 2026, day = 4) {

    override fun solve(input: List<String>): Answer {
        return Answer(
            part1 = input.sumOf { findMinimalAmountOfInstructions(it) }.toLong(),
            part2 = findMinimalAmountOfInstructions(input.joinToString("")).toLong()
        )
    }

    private fun findMinimalAmountOfInstructions(barcode: String): Int {
        for (instructions in 1..barcode.length) {
            if (canBePrintedWith(instructions, barcode)) return instructions
        }

        return barcode.length
    }

    fun canBePrintedWith(instructions: Int, barcode: String): Boolean {
        val pattern = CharArray(instructions) { UNKNOWN }

        for (chunk in barcode.chunked(instructions)) {
            for ((index, color) in chunk.withIndex()) {
                when {
                    color == UNKNOWN -> continue
                    pattern[index] == UNKNOWN -> pattern[index] = color
                    pattern[index] != color -> return false
                }
            }
        }

        return true
    }

}
