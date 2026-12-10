package xyz.grazen.year2026

import java.util.*
import kotlin.math.*
import kotlin.system.exitProcess


enum class Source { START, END }

fun main() {
    fun solve(s: List<CharArray>): Int {
        val n = s.size
        val m = s[0].size

        fun inBounds(i: Int, j: Int): Boolean {
            return i in 0..<n && j in 0..<m
        }

        val vis = Array(n) { BooleanArray(m) }
        val nRobots = s.sumOf { it.count { c -> c == '@' } }

        val pos2id = Array(n) { IntArray(m) { -1 } }
        val id2pos = Array(nRobots) { ArrayList<Pii>() }
        val start = IntArray(nRobots) { 0 }
        val end = IntArray(nRobots) { -1 }
        var curRobot = 0

        for (i in 0..<n) {
            for (j in 0..<m) {
                if (s[i][j] == '@') {
                    val r = curRobot++

                    fun dfs(i: Int, j: Int) {
                        if (!inBounds(i, j) || s[i][j] == '#' || vis[i][j]) return

                        vis[i][j] = true

                        val tid = id2pos[r].size
                        id2pos[r].add(Pair(i, j))
                        pos2id[i][j] = tid

                        if (s[i][j] == 'S')
                            end[r] = tid

                        for ((di, dj) in dirs)
                            dfs(i + di, j + dj)
                    }

                    dfs(i, j)

                }
            }
        }

        val sDist = Array(n) { IntArray(m) { -1 } }

        for (i in 0..<n) {
            for (j in 0..<m) {
                if (s[i][j] == 'S') {
                    val q = ArrayDeque<Pii>()

                    sDist[i][j] = 0
                    q.addLast(Pair(i, j))

                    while (q.isNotEmpty()) {
                        val (i, j) = q.removeFirst()
                        assert(sDist[i][j] != -1)

                        for ((di, dj) in dirs) {
                            if (s[i + di][j + dj] != '#' && sDist[i + di][j + dj] == -1) {
                                sDist[i + di][j + dj] = sDist[i][j] + 1
                                q.addLast(Pair(i + di, j + dj))
                            }
                        }
                    }
                }
            }
        }

        assert(end.none { it == -1 })

        data class IntArrayHash(val arr: IntArray) {
            override fun hashCode(): Int {
                return arr.contentHashCode()
            }

            override fun equals(other: Any?): Boolean {
                if (this === other) return true
                if (javaClass != other?.javaClass) return false

                other as IntArrayHash
                return arr.contentEquals(other.arr)
            }
        }

        fun move(ps: IntArray, di: Int, dj: Int): IntArray {
            val nps = ps.clone()

            for ((r, tid) in nps.withIndex()) {
                val pos = id2pos[r][tid]
                if (s[pos.first + di][pos.second + dj] != '#')
                    nps[r] = pos2id[pos.first + di][pos.second + dj]

                assert(nps[r] != -1)
            }

            return nps
        }

        fun h(ps: IntArray): Int {
            var res = 0
            for ((r, tid) in ps.withIndex()) {
                val (i, j) = id2pos[r][tid]
                res = max(res, sDist[i][j])
            }
            return res
        }

        val gScore = HashMap<IntArrayHash, Int>()
        val fScore = HashMap<IntArrayHash, Int>()

        val hstart = IntArrayHash(start)
        gScore[hstart] = 0
        fScore[hstart] = gScore[hstart]!! + h(start)

        val q = PriorityQueue<Pair<Int, IntArray>> { p1, p2 -> p1.first - p2.first }
        q.add(Pair(fScore[hstart]!!, start))

        while (q.isNotEmpty()) {
            val (f, ps) = q.remove()
            val hps = IntArrayHash(ps)
            if (f != fScore[hps]!!) continue

            val d = gScore[hps]!!
            if (ps.contentEquals(end)) return d


            for ((di, dj) in dirs) {
                val nps = move(ps, di, dj)
                val hnps = IntArrayHash(nps)

                if (hnps !in gScore || d + 1 < gScore[hnps]!!) {
                    gScore[hnps] = d + 1
                    fScore[hnps] = d + 1 + h(nps)
                    q.add(Pair(fScore[hnps]!!, nps))

                }

            }
        }

        throw RuntimeException()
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
