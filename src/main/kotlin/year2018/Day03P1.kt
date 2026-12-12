package xyz.grazen.year2018

import java.util.*
import kotlin.math.*

typealias Pii = Pair<Int, Int>

fun main() {
    val f = HashMap<Pii, Int>()
    while (true) {
        val words = (readlnOrNull() ?: break).split(" ")
        val (si, sj) = words[2].removeSuffix(":").split(",").map(String::toInt)
        val (n, m) = words[3].split("x").map(String::toInt)

        for (i in si..<si + n) {
            for (j in sj..<sj + m) {
                f[Pii(i, j)] = (f[Pii(i, j)] ?: 0) + 1
            }
        }
    }

    var ans = 0
    for ((_, c) in f)
        if (c > 1) ++ans
    println(ans)
}
