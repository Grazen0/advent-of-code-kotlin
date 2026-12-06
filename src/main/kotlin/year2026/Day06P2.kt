package xyz.grazen.year2026

import java.util.TreeMap
import kotlin.math.max
import kotlin.math.sqrt

fun main() {
    val adj = TreeMap<Int, ArrayList<Int>>()
    val ids = HashSet<Int>()

    while (true) {
        val s = readlnOrNull() ?: break
        val (srcStr, destsStr) = s.split('-')
        val src = srcStr.toInt()
        val dests = destsStr.split(',').map(String::toInt)
        ids.add(src)

        for (d in dests) {
            ids.add(d)
            adj.putIfAbsent(src, ArrayList())
            adj[src]!!.add(d)
            adj.putIfAbsent(d, ArrayList())
            adj[d]!!.add(src)
        }
    }

    val n = ids.size

    fun isCorner(i: Int): Boolean {
        return adj[i]!!.size == 2
    }

    fun isBorder(i: Int): Boolean {
        return adj[i]!!.size == 3
    }

    val s = sqrt(n.toDouble()).toInt()
    assert(s * s == n)

    val mat = Array(s) { Array(s) { -1 } }

    val corner = ids.find { isCorner(it) }!!

    var i = 0
    var j = 0
    var di = -1
    var dj = 0
    var cur = corner
    var prev = -1

    while (mat[i][j] != corner) {
        mat[i][j] = cur
        if (isCorner(cur)) di = dj.also { dj = -di }
        val next = adj[cur]!!.find { it != prev && (isBorder(it) || isCorner(it)) }!!
        i += di
        j += dj
        prev = cur
        cur = next
    }

    for (i in 1..<s - 1)
        for (j in 1..<s - 1)
            mat[i][j] = adj[mat[i - 1][j]]!!.find { it != mat[i - 1][j - 1] && it in adj[mat[i][j - 1]]!! }!!


    var i1 = 0
    var j1 = 0
    var i2 = 0
    var j2 = 0
    var i2026 = 0
    var j2026 = 0

    for (i in 0..<s) {
        for (j in 0..<s) {
            if (mat[i][j] == 1) {
                i1 = i
                j1 = j
            }
            if (mat[i][j] == 2) {
                i2 = i
                j2 = j
            }
            if (mat[i][j] == 2026) {
                i2026 = i
                j2026 = j
            }
        }
    }

    data class Pos(val i: Int, val j: Int)

    val base = Pos(47, 30) // position of 1
    val target2 = Pos(29 - base.i, 59 - base.j)
    var p2 = Pos(i2 - i1, j2 - j1)
    var pa = Pos(i2026 - i1, j2026 - j1)
    var p2Flip = Pos(i1 - i2, j2 - j1)
    var paFlip = Pos(i1 - i2026, j2026 - j1)

    for (i in 0..<4) {
        if (p2 == target2)
            println("${pa.i + base.i},${pa.j + base.j}")

        if (p2Flip == target2)
            println("${paFlip.i + base.i},${paFlip.j + base.j}")

        p2 = Pos(-p2.j, p2.i)
        pa = Pos(-pa.j, pa.i)
        p2Flip = Pos(-p2Flip.j, p2Flip.i)
        paFlip = Pos(-paFlip.j, paFlip.i)
    }
}
