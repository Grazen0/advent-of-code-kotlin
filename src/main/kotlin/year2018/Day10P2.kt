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

    var t = 0

    while (true) {
        ++t

        for (i in p.indices)
            p[i] = Pair(p[i].first + v[i].first, p[i].second + v[i].second)

        val s = p.toSet()

        for ((x, y) in s) {
            if ((0..<8).all { Pii(x, y + it) in s }) {
                println(t)
                return
            }
        }
    }
}

