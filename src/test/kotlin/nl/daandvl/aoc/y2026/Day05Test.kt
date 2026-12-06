package nl.daandvl.aoc.y2026

import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.CsvSource
import kotlin.test.Test
import kotlin.test.assertEquals

class Day05Test {
    private fun solve(buttons: String) = Day05().solve(listOf(buttons))

    @Test
    fun `part 1 example sums every number reachable in three presses`() {
        assertEquals(4268L, solve("[9] [*9] [/2] [1->9] [oct] [bksp]").part1)
    }

    @ParameterizedTest(name = "{0} -> {1}")
    @CsvSource(
        delimiter = ';',
        value = [
            "[5]; 615",
            "[bksp]; 0",
            "[/2]; 0",
            "[*9]; 0",
            "[0->8]; 8",
            "[9] [*11]; 2196",
        ],
    )
    fun `part 1 sum for small button sets`(buttons: String, sum: Long) {
        assertEquals(sum, solve(buttons).part1)
    }

    @Test
    fun `part 1 counts each reachable number once`() {
        assertEquals(solve("[9]").part1, solve("[9] [9]").part1)
    }

    @Test
    fun `part 2 example sums every number reachable with any number of presses`() {
        assertEquals(35332647L, solve("[9] [*9] [/2] [1->9] [oct] [bksp]").part2)
    }

    @ParameterizedTest(name = "{0} -> {1}")
    @CsvSource(
        delimiter = ';',
        value = [
            "[bksp]; 0",
            "[/2]; 0",
            "[*9]; 0",
            "[0->8]; 8",
            "[9] [bksp]; 11106",
            "[9] [*11]; 12195",
        ],
    )
    fun `part 2 sum for small button sets`(buttons: String, sum: Long) {
        assertEquals(sum, solve(buttons).part2)
    }

    @Test
    fun `part 2 ignores a press that would exceed four digits`() {
        assertEquals(5555L + 555L + 55L + 5L, solve("[5]").part2)
    }

    @Test
    fun `part 2 multiplying 4096 by 2 gives 8192 and a further press does nothing`() {
        assertEquals(4096L + 8192L, solve("[4096] [*2]").part2)
    }

    @Test
    fun `part 2 counts each reachable number once`() {
        assertEquals(solve("[9]").part2, solve("[9] [9]").part2)
    }
}
