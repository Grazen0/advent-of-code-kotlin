package xyz.grazen.year2026

import kotlin.math.min

fun main() {
    val s = System.`in`.bufferedReader().readText().trim().lines()
    val n = s.size
    val m = s[0].length

    fun isHash(i: Int, j: Int): Boolean {
        return i in 0..<n && j in 0..<m && s[i][j] == '#'
    }

    fun valid(i1: Int, j1: Int, i2: Int, j2: Int): Boolean {
        val di = i2 - i1
        val dj = j2 - j1

        return isHash(i1, j1) && isHash(i2, j2) && isHash(i2 - dj, j2 + di) && isHash(i1 - dj, j1 + di)
    }

    var ans = 0

    for (i1 in 0..<n) {
        for (j1 in 0..<m) {
            for (i2 in i1 + 1..<n) {
                for (j2 in j1..<m) {
                    if ((i1 != i2 || j1 != j2) && valid(i1, j1, i2, j2))
                        ++ans
                }
            }
        }
    }

    println(ans)
}
