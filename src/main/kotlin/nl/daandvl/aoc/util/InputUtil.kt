package nl.daandvl.aoc.util

fun List<String>.toLongList(): List<Long> = map { it.trim().toLong() }
