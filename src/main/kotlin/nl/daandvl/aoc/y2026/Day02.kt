package nl.daandvl.aoc.y2026

import nl.daandvl.aoc.Answer
import nl.daandvl.aoc.Solution
import nl.daandvl.aoc.SolutionRunner

fun main() = SolutionRunner.run(Day02())

private typealias Program = String

// Challenge: https://adventofcode.com/2026/day/2
class Day02 : Solution(year = 2026, day = 2) {

    private val pattern = "roygbv"

    // The pattern always starts with r, so you HAVE to start with it to move 6 steps.
    // The best next options are:
    // - v with 5 steps
    // - b with 4 steps from r and 5 steps from
    // - ...
    private val optimized = "rvbgyo"

    private fun Program.optimized(): String = toList()
        .sortedBy { optimized.indexOf(it) }
        .joinToString("")

    override fun solve(input: List<String>): Answer {
        val program: Program = input[0]

        return Answer(
            part1 = executeProgram(program),
            part2 = executeProgram(program.optimized()),
        )
    }

    fun executeProgram(program: String): Long {
        var position = 0L

        for (colorTo in program) {
            val relativePosition = position % pattern.length
            val relativeColorLocation = pattern.indexOf(colorTo)

            val steps = when {
                relativePosition < relativeColorLocation -> relativeColorLocation - relativePosition
                else -> pattern.length - relativePosition + relativeColorLocation
            }

            position += steps
        }

        return position
    }

}
