package xyz.grazen.year2026

import kotlin.math.*

val up = Pair(-1, 0)
val down = Pair(1, 0)
val left = Pair(0, -1)
val right = Pair(0, 1)
val dirs = arrayOf(up, down, left, right)

var wires = arrayOf(
    arrayOf(left, right),
    arrayOf(up, down),
    arrayOf(left, up),
    arrayOf(left, down),
    arrayOf(right, up),
    arrayOf(right, down),
)

sealed class WireCell {
    data object Unknown : WireCell() {
        override fun toString(): String {
            return "."
        }
    }

    data object Wall : WireCell() {
        override fun toString(): String {
            return "#"
        }
    }

    data class Wire(val ends: Array<Pair<Int, Int>>) : WireCell() {
        override fun equals(other: Any?): Boolean {
            if (this === other) return true
            if (javaClass != other?.javaClass) return false

            other as Wire

            if (!ends.contentEquals(other.ends)) return false

            return true
        }

        override fun hashCode(): Int {
            return ends.contentHashCode()
        }

        fun getch(): Char {
            assert(ends.size == 2)
            if (left in ends && right in ends)
                return '-'
            if (up in ends && down in ends)
                return '|'
            if (left in ends && up in ends)
                return 'J'
            if (left in ends && down in ends)
                return '7'
            if (right in ends && up in ends)
                return 'L'
            if (right in ends && down in ends)
                return 'F'

            throw RuntimeException()
        }

        override fun toString(): String {
            return getch().toString()
        }
    }
}

fun main() {
    val t = Array(256) { -1L }
    t['|'.code] = 2
    t['-'.code] = 3
    t['F'.code] = 5
    t['7'.code] = 7
    t['L'.code] = 11
    t['J'.code] = 13

    var s = System.`in`.bufferedReader().readLines().map(String::toCharArray)
    val n = s.size
    val m = s[0].size

    val mat = Array(n) { i ->
        Array(m) { j ->
            when (s[i][j]) {
                '.' -> WireCell.Unknown
                '#' -> WireCell.Wall
                '-' -> WireCell.Wire(arrayOf(left, right))
                '|' -> WireCell.Wire(arrayOf(up, down))
                'F' -> WireCell.Wire(arrayOf(down, right))
                '7' -> WireCell.Wire(arrayOf(left, down))
                'J' -> WireCell.Wire(arrayOf(left, up))
                'L' -> WireCell.Wire(arrayOf(up, right))
                else -> throw RuntimeException()
            }
        }
    }

    fun inBounds(i: Int, j: Int): Boolean {
        return i in 0..<n && j in 0..<m
    }

    val cands = Array(n) { i ->
        Array(m) { j ->
            wires.filter { ends ->
                ends.none { (di, dj) ->
                    !inBounds(i + di, j + dj)
                            || mat[i + di][j + dj] == WireCell.Wall
                }
            }.toMutableList()
        }
    }

    while (true) {
        var exit = true
        for ((i, row) in mat.withIndex()) {
            for ((j, c) in row.withIndex()) {
                if (c is WireCell.Wire) {
                    for ((di, dj) in dirs) {
                        if (Pair(di, dj) in c.ends) {
                            assert(inBounds(i + di, j + dj))
                            if (mat[i + di][j + dj] == WireCell.Unknown)
                                cands[i + di][j + dj].removeIf { ends -> Pair(-di, -dj) !in ends }
                        } else if (inBounds(i + di, j + dj)) {
                            cands[i + di][j + dj].removeIf { ends -> Pair(-di, -dj) in ends }
                        }
                    }
                }
            }
        }

        for (i in 0..<n) {
            for (j in 0..<m) {
                if (mat[i][j] != WireCell.Unknown) continue

                assert(cands[i][j].isNotEmpty())
                if (cands[i][j].size == 1) {
                    mat[i][j] = WireCell.Wire(cands[i][j][0])
                    exit = false
                }
            }
        }


        if (exit) break
    }

    var ans = 0L
    for ((i, row) in mat.withIndex()) {
        for ((j, c) in row.withIndex())
            if (c is WireCell.Wire)
                ans += (1L + i + 1000L * j) * t[c.getch().code]
    }
    println(ans)
}
