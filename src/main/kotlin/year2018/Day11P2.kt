package xyz.grazen.year2018

import java.util.*
import kotlin.math.*

fun main() {
    val n = 300
    val sid = readln().toInt()
    val p = Array(n) { x ->
        IntArray(n) { y ->
            val rackId = x + 11
            var pow = rackId * (y + 1)
            pow += sid
            pow *= rackId
            pow = (pow / 100) % 10
            pow -= 5
            pow
        }
    }

    val ps = Array(n + 1) { IntArray(n + 1) }

    for (i in 0..<n)
        for (j in 0..<n)
            ps[i + 1][j + 1] = ps[i + 1][j] + ps[i][j + 1] - ps[i][j] + p[i][j]


    var ans = Triple(0, 0, 0)
    var ansSum = 0

    for (x in 0..<n) {
        for (y in 0..<n) {
            for (l in 1..min(n - x, n - y)) {
                val sum = ps[x + l][y + l] - ps[x + l][y] - ps[x][y + l] + ps[x][y]
                if (sum > ansSum) {
                    ansSum = sum
                    ans = Triple(x, y, l)
                }
            }


        }
    }

    println("${ans.first + 1},${ans.second + 1},${ans.third}")
}
