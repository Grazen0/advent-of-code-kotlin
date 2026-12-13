package xyz.grazen.year2018

import java.util.*
import kotlin.math.*

fun main() {
    val pts = System.`in`.bufferedReader().readAllLines().map { s ->
        val (i, j) = s.split(", ").map(String::toInt)
        Pair(i, j)
    }

    val minI = pts.minOf { it.first } - 1
    val maxI = pts.maxOf { it.first } + 1
    val minJ = pts.minOf { it.second } - 1
    val maxJ = pts.maxOf { it.second } + 1
}
