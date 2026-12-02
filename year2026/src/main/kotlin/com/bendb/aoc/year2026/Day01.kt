package com.bendb.aoc.year2026

object Day01 {
  fun partOne(input: String): Long {
    val map = mutableMapOf<Long, Long>()
    for (line in input.lines().map { it.toLong() }) {
      if (line in map) {
        map[line] = map[line]!! + 1
      } else {
        map[line] = 1
      }
    }

    val topThree = map.asSequence()
      .sortedByDescending { it.value }
      .map { it.key }
      .take(3)
      .toList()

    return topThree[0] * topThree[1] * topThree[2]
  }

  fun partTwo(input: String): Long {
    val map = mutableMapOf<Long, Long>()
    for (line in input.lines().map { it.toLong() }) {
      if (line in map) {
        map[line] = map[line]!! + 1
      } else {
        map[line] = 1
      }
    }

    val topThree = map.asSequence()
      .sortedBy { it.value }
      .map { it.key }
      .take(3)
      .toList()

    return topThree[0] * topThree[1] * topThree[2]
  }
}
