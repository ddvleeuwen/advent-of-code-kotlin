package nl.daandvl.aoc.y2026

import org.junit.jupiter.api.TestInstance
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.Arguments
import org.junit.jupiter.params.provider.Arguments.arguments
import org.junit.jupiter.params.provider.MethodSource
import kotlin.test.assertEquals

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
class Day03Test {
    private fun solve(map: String) = Day03().solve(map.trimIndent().lines())

    private val aligned = """
        #...#
        .....
        .....
        .....
        #...#
    """

    private val random = """
        #.###
        .##.#
        ##.##
        .#.#.
        .##.#
    """

    private val sevenBySeven = """
        #######
        #######
        #######
        #######
        #######
        #######
        #######
    """

    fun alignedSquares(): List<Arguments> = listOf(
        arguments("one square: corners", aligned, 1L),
        arguments(
            "one square: offset", """
            .#..#
            .....
            .....
            .#..#
            .....
            """, 1L
        ),
        arguments(
            "one square: 2x2 block", """
            .....
            .....
            .##..
            .##..
            .....
            """, 1L
        ),
        arguments("one square: random", random, 1L),
        arguments(
            "two squares: 4x4", """
            #..#
            .##.
            .##.
            #..#
            """, 2L
        ),
        arguments(
            "two squares: 5x5 corner and edge", """
            #...#
            .....
            ..#.#
            .....
            #.#.#
            """, 2L
        ),
        arguments(
            "two squares: 7x7", """
            #...#..
            .......
            ..#...#
            .......
            #...#..
            .......
            ..#...#
            """, 2L
        ),
        arguments(
            "two squares: 5x5 blocks", """
            .##..
            .##.#
            .....
            #.##.
            ..##.
            """, 2L
        ),
        arguments(
            "five squares: spaced", """
            #.#.#
            .....
            #.#.#
            .....
            #.#.#
            """, 5L
        ),
        arguments(
            "thirty squares: full 5x5", """
            #####
            #####
            #####
            #####
            #####
            """, 30L
        ),
    )

    fun rotatedSquares(): List<Arguments> = listOf(
        arguments("one square: corners", aligned, 1L),
        arguments(
            "one square: tilted", """
            .#...
            ....#
            .....
            #....
            ...#.
            """, 1L
        ),
        arguments(
            "one square: diamond", """
            ..#..
            .....
            #...#
            .....
            ..#..
            """, 1L
        ),
        arguments(
            "one square: large tilted", """
            ....#..
            .......
            #......
            .......
            ......#
            .......
            ..#....
            """, 1L
        ),
        arguments(
            "six squares: aligned grid", """
            #..#..#
            .......
            .......
            #..#..#
            .......
            .......
            #..#..#
            """, 6L
        ),
        arguments(
            "six squares: rotated grid", """
            ..#....
            ....#..
            .#....#
            ...#...
            #....#.
            ..#....
            ....#..
            """, 6L
        ),
        arguments("five squares: random", random, 5L),
        arguments("196 squares: full 7x7", sevenBySeven, 196L),
    )

    @ParameterizedTest(name = "{0}")
    @MethodSource("alignedSquares")
    fun `part 1 counts grid-aligned squares`(name: String, map: String, count: Long) {
        assertEquals(count, solve(map).part1)
    }

    @ParameterizedTest(name = "{0}")
    @MethodSource("rotatedSquares")
    fun `part 2 counts squares at any rotation`(name: String, map: String, count: Long) {
        assertEquals(count, solve(map).part2)
    }
}
