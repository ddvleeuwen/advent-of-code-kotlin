package nl.daandvl.aoc.y2026

import nl.daandvl.aoc.Answer
import nl.daandvl.aoc.Solution
import nl.daandvl.aoc.SolutionRunner
import nl.daandvl.aoc.util.toLongList

fun main() = SolutionRunner.run(Day01())

// Challenge: https://adventofcode.com/2026/day/1
class Day01 : Solution(year = 2026, day = 1) {

    override fun solve(input: List<String>): Answer {
        val sortedIds = input.toLongList()
            .groupingBy { it }
            .eachCount()
            .entries
            .sortedBy { it.value }

        return Answer(
            part1 = sortedIds.reversed().takeThreeAndMultiply(),
            part2 = sortedIds.takeThreeAndMultiply(),
        )
    }

    private fun List<Map.Entry<Long, Int>>.takeThreeAndMultiply(): Long =
        take(3).map { it.key }.reduce { acc, id -> acc * id }

}
