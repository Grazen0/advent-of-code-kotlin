package xyz.grazen.year2018

import java.util.*
import java.math.*
import kotlin.math.*

fun main() {
    val s = System.`in`.bufferedReader().readLines().map { it.toCharArray() }
    val n = s.size
    val m = s[0].size
    val carts = ArrayList<Pair<Pii, Int>>()
    val turn = ArrayList<Int>()

    for (i in 0..<n) {
        for (j in 0..<m) {
            if (s[i][j] in "<>v^") {
                val dir = when (s[i][j]) {
                    '<' -> iLeft
                    '>' -> iRight
                    '^' -> iUp
                    'v' -> iDown
                    else -> throw RuntimeException()
                }

                if (dir in arrayOf(iLeft, iRight))
                    s[i][j] = '-'
                else
                    s[i][j] = '|'

                carts.add(Pair(Pii(i, j), dir))
                turn.add(0)
            }
        }
    }

    val crashed = BooleanArray(carts.size)

    while (true) {
        val order = carts.indices.sortedBy { idx ->
            val (i, j) = carts[idx].first
            (i * m) + j
        }

        for (c in order) {
            if (crashed[c]) continue

            val (p, d) = carts[c]
            val np = Pair(p.first + dirs[d].first, p.second + dirs[d].second)

            val crash = carts.withIndex().indexOfFirst { (i, cart) -> !crashed[i] && cart.first == np }
            if (crash != -1) {
                crashed[crash] = true
                crashed[c] = true

                continue
            }

            var nd = d

            assert(s[np.first][np.second] != ' ')
            if (s[np.first][np.second] == '|') {
                assert(d in arrayOf(iUp, iDown))
            } else if (s[np.first][np.second] == '-') {
                assert(d in arrayOf(iLeft, iRight))
            } else if (s[np.first][np.second] == '/') {
                nd = when (d) {
                    iDown -> iLeft
                    iLeft -> iDown
                    iRight -> iUp
                    iUp -> iRight
                    else -> throw RuntimeException()
                }
            } else if (s[np.first][np.second] == '\\') {
                nd = when (d) {
                    iDown -> iRight
                    iRight -> iDown
                    iUp -> iLeft
                    iLeft -> iUp
                    else -> throw RuntimeException()
                }
            } else if (s[np.first][np.second] == '+') {
                nd = when (turn[c]) {
                    0 -> (d + 1) % 4
                    1 -> d
                    2 -> ((d - 1) + 4) % 4
                    else -> throw RuntimeException()
                }
                turn[c] = (turn[c] + 1) % 3
            }

            carts[c] = Pair(np, nd)
        }

        if (crashed.count { !it } == 1) {
            val (_, cart) = carts.withIndex().find { (i, cart) -> !crashed[i] }!!
            println("${cart.first.second},${cart.first.first}")
            return
        }

    }
}
