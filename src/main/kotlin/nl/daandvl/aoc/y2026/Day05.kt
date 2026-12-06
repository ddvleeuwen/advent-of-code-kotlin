package nl.daandvl.aoc.y2026

import nl.daandvl.aoc.Answer
import nl.daandvl.aoc.Solution
import nl.daandvl.aoc.SolutionRunner

fun main() = SolutionRunner.run(Day05())

// Challenge: https://adventofcode.com/2026/day/5
class Day05 : Solution(year = 2026, day = 5) {

    override fun solve(input: List<String>): Answer {
        val buttons = input[0].split(" ")

        return Answer(
            part1 = reachable(buttons, maxPresses = 3).sum(),
            // Use a really high number we won't ever reach anyway as limit
            part2 = reachable(buttons, maxPresses = Int.MAX_VALUE).sum(),
        )
    }

    private fun reachable(buttons: List<String>, maxPresses: Int): Set<Long> {
        val seen = mutableSetOf(0L)
        var newNumbers = setOf(0L)
        var presses = 0
        while (newNumbers.isNotEmpty() && presses < maxPresses) {
            newNumbers = newNumbers
                .flatMap { value -> buttons.map { press(it, value) } }
                .filter { seen.add(it) }
                .toSet()
            presses++
        }
        return seen
    }

    private fun press(button: String, value: Long): Long  {
        val stripped = button.substring(1, button.length - 1)
        val result = when {
            stripped == "bksp" -> value / 10
            stripped == "oct" -> value.toString(8).toLong()
            stripped.startsWith('*') -> value * stripped.drop(1).toLong()
            stripped.startsWith('/') -> value / stripped.drop(1).toLong()
            stripped.contains("->") -> {
                val values = stripped.split("->")
                value.toString().replace(values[0], values[1]).toLong()
            }
            else -> value * 10 + stripped.toLong()
        }
        return if (result > 9999) value else result
    }
}
