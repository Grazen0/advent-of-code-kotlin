package xyz.grazen.year2026

import java.util.TreeMap

fun main() {
    var nums = System.`in`.bufferedReader().readLines().map(String::toInt)
    var freq = nums.groupingBy { it }.eachCount()
    val ans = freq.entries
        .sortedBy { it.value }
        .take(3)
        .fold(1) { acc, entry -> acc * entry.key }

    println(ans)
}
