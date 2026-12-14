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

    var ans = Pii(0, 0)
    var ansSum = 0

    for (x in 0..<n - 2) {
        for (y in 0..<n - 2) {
            var sum = 0
            for (dx in 0..<3)
                for (dy in 0..<3)
                    sum += p[x + dx][y + dy]


            if (sum > ansSum) {
                ansSum = sum
                ans = Pii(x, y)
            }
        }
    }

    println("${ans.first + 1},${ans.second + 1}")
}
