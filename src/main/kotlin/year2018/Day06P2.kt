package xyz.grazen.year2018

import java.util.*
import kotlin.math.*

fun main() {
    val pts = System.`in`.bufferedReader().readAllLines().map { s ->
        val (i, j) = s.split(", ").map(String::toInt)
        Pair(i, j)
    }

    val minI = pts.minOf { it.first } - 1000
    val maxI = pts.maxOf { it.first } + 1000
    val minJ = pts.minOf { it.second } - 1000
    val maxJ = pts.maxOf { it.second } + 1000


    var ans = 0
    for (i in minI..maxI) {
        for (j in minJ..maxJ) {
            val sum = pts.sumOf { abs(i - it.first) + abs(j - it.second) }
            if (sum < 10000) {
                ++ans
            }
        }
    }
    println(ans)
}

