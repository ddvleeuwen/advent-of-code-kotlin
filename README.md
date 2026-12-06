# AdventOfCode 2026 Solutions :christmas_tree:
This repository contains my solutions to the [AdventOfCode](https://adventofcode.com) challenges.

## :sparkles: Kotlin
This year I'm doing AOC in Kotlin. I wanted to challenge myself by learning the basics of the language over the weekend. After making the solution for the day I spend some extra time making it pretty before I put it on GitHub, hoping this will improve my learning process.

**Built with:** Kotlin 2.4, Java 25, Gradle and JUnit 5.

### :alembic: Expect some weird patterns
You might run into code here that looks over-engineered or just plain odd. That's on purpose! I want to try out and learn as much Kotlin as I can, even when a feature isn't needed to make the solution run (e.g. `typealias` or an extension function). Think of this repo as a playground first and a showcase of "the simplest possible solution" second.

## :robot: AI usage
The use of AI in Advent of Code is a sensitive topic, so I want to be **transparent** about how I use it:

1. **Solving:** I design each solution by hand, sketching the approach on paper, and then implement it myself. AI plays no part in solving the puzzle.
2. **Review:** Only after AdventOfCode has accepted both of my answers and the stars are earned :star:, I use AI as a reviewer. I ask it whether I missed any Kotlin-specific features or standards that would improve my code.

## :warning: Disclaimer
**[Because the competition is still ongoing](https://adventofcode.com/2026) please do NOT use my solutions to gain
an unfair advantage on friends, coworkers or anyone else you may be in a private leaderboard with.
Competing against a cheater will take away people's fun, and I don't want to be the reason for that.**

## :thinking: FAQ

### :christmas_tree: What is AdventOfCode?
[Advent of Code is an Advent calendar of small programming puzzles for a variety of skill sets and skill levels that can be solved in any programming language you like.](https://adventofcode.com/2026/about)
People use them as a speed contest, interview prep, company training, university coursework, practice problems, or to challenge each other.

Challenges are released each day from the 1st to 25th of December.

### :snowflake: Where can I find your solutions?
My solutions can be found in [this package](src/main/kotlin/nl/daandvl/aoc/y2026), with their tests in the matching [test package](src/test/kotlin/nl/daandvl/aoc/y2026).

### :gear: How does it work?
Every day is a small class that implements `Solution` and returns its answers for part 1 and part 2. The `SolutionRunner` finds the matching input file, feeds it to the solution and prints the results.

### :test_tube: Do you write tests?
Yep! I'm doing this AOC test-first: I turn the examples from the puzzle description into tests, and use them when I write the solution before running against the actual input.

### :pencil: How can I run these solutions or make my own with this framework?
Awesome that you want to expand this codebase! To use this locally against your own puzzle input, you have to follow some steps:

1. Make sure you have JDK 25 installed;
2. Run `main` in `Main.kt` from your IDE to run all days, or the `main` in a single `DayXX.kt` to run just that day;
3. The first run creates an empty `input/<year>-day-<day>.txt` file for you and tells you where it is;
4. Paste your puzzle input into that file and run again

Want to check that everything still works? Run `./gradlew test`.
