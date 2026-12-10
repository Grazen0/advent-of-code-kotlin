package xyz.grazen.year2026

import java.util.*
import kotlin.system.exitProcess

fun main() {
    fun solve(s: List<CharArray>): Int {
        val n = s.size
        val m = s[0].size

        fun inBounds(i: Int, j: Int): Boolean {
            return i in 0..<n && j in 0..<m
        }

        val dist = Array(n) { Array(m) { -1 } }
        val q = ArrayDeque<Pii>()

        for (i in 0..<n) {
            for (j in 0..<m) {
                if (s[i][j] == '@') {
                    dist[i][j] = 0
                    q.addLast(Pair(i, j))
                }
            }
        }

        while (q.isNotEmpty()) {
            val (i, j) = q.removeFirst()
            assert(dist[i][j] != -1)

            for ((di, dj) in dirs) {
                if (inBounds(i + di, j + dj) && s[i][j] != '#' && dist[i + di][j + dj] == -1) {
                    dist[i + di][j + dj] = dist[i][j] + 1
                    q.addLast(Pair(i + di, j + dj))
                }
            }
        }

        var sum = 0

        for (i in 0..<n) {
            for (j in 0..<m) {
                if (s[i][j] == 'S') {
                    assert(dist[i][j] != -1)
                    sum += dist[i][j]
                }
            }
        }

        return sum
    }

    var lines = System.`in`.bufferedReader().readAllLines()
    var i = 0

    var ans = 1L

    while (i < lines.size) {
        var len = 1
        while (i + len < lines.size && lines[i + len] != "")
            ++len

        val s = lines.slice(i..<i + len).map(String::toCharArray)

        ans *= solve(s)
        i += len + 1
    }

    println(ans)
}
