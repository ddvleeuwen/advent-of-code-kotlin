package nl.daandvl.aoc

data class Answer(val part1: Any? = null, val part2: Any? = null)

abstract class Solution(val year: Int, val day: Int) {
    abstract fun solve(input: List<String>): Answer
}
