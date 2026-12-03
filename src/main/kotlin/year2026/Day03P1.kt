package xyz.grazen.year2026

import kotlin.math.min

fun main() {
    val s = System.`in`.bufferedReader().readText().trim().lines()

    val n = s.size
    val m = s[0].length

    var ans = 0

    for (i in 0..<n) {
        for (j in 0..<m) {
            for (l in 2..min(n - i, m - j)) {
                if (s[i][j] == '#' && s[i + l - 1][j] == '#' && s[i][j + l - 1] == '#' && s[i + l - 1][j + l - 1] == '#')
                    ++ans
            }
        }
    }

    println(ans)
}
