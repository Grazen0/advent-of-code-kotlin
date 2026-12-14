package xyz.grazen.year2018

import java.util.*
import java.math.*
import kotlin.math.*

const val iUp = 0
const val iLeft = 1
const val iDown = 2
const val iRight = 3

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

    while (true) {
        val order = carts.indices.sortedBy { idx ->
            val (i, j) = carts[idx].first
            (i * m) + j
        }

        for (c in order) {
            val (p, d) = carts[c]
            val np = Pair(p.first + dirs[d].first, p.second + dirs[d].second)

            if (carts.find { (p, _) -> p == np } != null) {
                println("${np.second},${np.first}")
                return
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
    }
}
