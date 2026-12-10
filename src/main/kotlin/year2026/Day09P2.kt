package xyz.grazen.year2026

import java.util.*
import kotlin.system.exitProcess

typealias Pii = Pair<Int, Int>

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

    fun enc(i: Int, j: Int): Int {
        assert(inBounds(i, j))
        return (i * m) + j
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

    fun updateCandidatesAroundWire(i: Int, j: Int, removed: ArrayList<Pair<Pii, Array<Pii>>>?) {
        val c = mat[i][j] as WireCell.Wire

        for ((di, dj) in dirs) {
            if (Pair(di, dj) in c.ends) {
                assert(inBounds(i + di, j + dj))

                if (mat[i + di][j + dj] == WireCell.Unknown) {
                    val iter = cands[i + di][j + dj].iterator()
                    while (iter.hasNext()) {
                        val ends = iter.next()
                        if (Pair(-di, -dj) !in ends) {
                            removed?.add(Pair(Pair(i + di, j + dj), ends))
                            iter.remove()
                        }
                    }
                }
            } else if (inBounds(i + di, j + dj)) {
                if (mat[i + di][j + dj] == WireCell.Unknown) {
                    val iter = cands[i + di][j + dj].iterator()
                    while (iter.hasNext()) {
                        val ends = iter.next()
                        if (Pair(-di, -dj) in ends) {
                            removed?.add(Pair(Pair(i + di, j + dj), ends))
                            iter.remove()
                        }
                    }
                }
            }

        }
    }

    while (true) {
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

        var exit = true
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

    fun computeZones(): ArrayList<ArrayList<Pii>> {
        val vis = Array(n) { Array(m) { false } }

        fun dfsZone(i: Int, j: Int, out: ArrayList<Pii>) {
            if (!inBounds(i, j) || vis[i][j] || mat[i][j] != WireCell.Unknown) return
            vis[i][j] = true
            out.add(Pair(i, j))

            for ((di, dj) in dirs)
                dfsZone(i + di, j + dj, out)
        }

        val zones = ArrayList<ArrayList<Pii>>()
        for (i in 0..<n) {
            for (j in 0..<m) {
                if (!vis[i][j] && mat[i][j] == WireCell.Unknown) {
                    val cells = ArrayList<Pii>()
                    dfsZone(i, j, cells)
                    zones.add(cells)
                }
            }
        }

        return zones
    }

    fun checkValid(zone: List<Pii>): Boolean {
        val vis = Array(n) { Array(m) { false } }

        if (mat.all { WireCell.Unknown !in it }) {
            val st = ArrayList<Pii>()
            var cnt = 0
            st.add(Pair(0, 0))

            while (st.isNotEmpty()) {
                val (i, j) = st.removeLast()
                assert(inBounds(i, j))
                if (vis[i][j]) continue

                vis[i][j] = true
                ++cnt

                val c = mat[i][j] as WireCell.Wire
                for ((di, dj) in c.ends)
                    st.add(Pair(i + di, j + dj))
            }

            return (0..<n).all { i -> (0..<m).all { j -> mat[i][j] is WireCell.Wall || vis[i][j] } }
        }


        fun dfsFindLoop(si: Int, sj: Int): Boolean {
            val st = ArrayList<Pair<Pii, Pii>>()
            st.add(Pair(Pair(si, sj), Pair(si, sj)))

            while (st.isNotEmpty()) {
                val (pos, par) = st.removeLast()
                val (i, j) = pos

                assert(inBounds(i, j))
                if (vis[i][j]) return true

                val c = mat[i][j]
                if (c !is WireCell.Wire) {
                    assert(c is WireCell.Unknown)
                    continue
                }

                vis[i][j] = true

                for ((di, dj) in c.ends) {
                    val npos = Pair(i + di, j + dj)
                    if (npos != par)
                        st.add(Pair(npos, pos))
                }

            }

            return false
        }

        for ((i, j) in zone) {
            assert(mat[i][j] is WireCell.Wire)
            if (!vis[i][j] && dfsFindLoop(i, j)) return false
        }

        return true
    }

    while (true) {
        val zones = computeZones()
        val zSols = Array(zones.size) { ArrayList<Array<Array<Pii>>>() }

        if (zones.isEmpty()) break

        var exit = true

        for ((zId, zone) in zones.withIndex()) {
            fun backtrack(idx: Int) {
                if (idx == zone.size) {
                    if (checkValid(zone)) {
                        val sol = zone.map { (i, j) ->
                            (mat[i][j] as WireCell.Wire).ends
                        }.toTypedArray()

                        zSols[zId].add(sol)
                    }
                    return
                }

                val (i, j) = zone[idx]
                assert(mat[i][j] == WireCell.Unknown)

                for (cand in cands[i][j]) {
                    mat[i][j] = WireCell.Wire(cand)

                    val removed = ArrayList<Pair<Pii, Array<Pii>>>()
                    updateCandidatesAroundWire(i, j, removed)

                    backtrack(idx + 1)

                    for ((pos, ends) in removed) {
                        val (i, j) = pos
                        cands[i][j].add(ends)
                    }


                    mat[i][j] = WireCell.Unknown
                }
            }


            backtrack(0)
            assert(zSols[zId].isNotEmpty())

            if (zSols[zId].size == 1) {
                exit = false
                for ((idx, ends) in zSols[zId][0].withIndex()) {
                    val (i, j) = zone[idx]
                    mat[i][j] = WireCell.Wire(ends)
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
