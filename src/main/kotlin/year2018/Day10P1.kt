package xyz.grazen.year2018

import java.util.*
import kotlin.math.*

fun main() {
    val (pl, v) = System.`in`.bufferedReader().readAllLines().map { s ->
        val res = Regex("""position=<\s*(-?\d+),\s*(-?\d+)> velocity=<\s*(-?\d+),\s*(-?\d+)>""")
            .matchEntire(s)!!
        val (x, y, vx, vy) = res.groupValues.drop(1).map(String::toInt)
        Pair(Pair(x, y), Pair(vx, vy))
    }.unzip()

    val p = pl.toMutableList()

    while (true) {
        for (i in p.indices)
            p[i] = Pair(p[i].first + v[i].first, p[i].second + v[i].second)

        val s = p.toSet()

        for ((x, y) in s) {
            if ((0..<8).all { Pii(x, y + it) in s }) {
                val minX = p.minOf { it.first }
                val maxX = p.maxOf { it.first }
                val minY = p.minOf { it.second }
                val maxY = p.maxOf { it.second }
                for (y in minY..maxY) {
                    for (x in minX..maxX)
                        print(if (Pii(x, y) in s) "#" else ".")
                    println()
                }
                return
            }
        }
    }
}
