package xyz.grazen.year2026

import kotlin.math.*

fun gauss(a: ArrayList<DoubleArray>): DoubleArray? {
    val eps = 1e-9

    val n = a.size
    val m = a[0].size - 1

    val where = IntArray(m) { -1 }

    var col = 0
    var row = 0
    while (col < m && row < n) {
        var sel = row
        for (i in row..<n)
            if (abs(a[i][col]) > abs(a[sel][col]))
                sel = i

        if (abs(a[sel][col]) < eps) {
            ++col
            continue
        }

        a[sel] = a[row].also { a[row] = a[sel] }
        where[col] = row

        val c = a[row][col]
        for (i in col..m)
            a[row][i] /= c

        for (i in row + 1..<n) {
            val c = a[i][col]
            for (j in col..m)
                a[i][j] -= a[row][j] * c
        }

        ++row
        ++col
    }

    val ans = DoubleArray(m) { Double.NaN }

    for (j in m - 1 downTo 0) {
        if (where[j] != -1) {
            ans[j] = a[where[j]][m]
            for (i in 0..<where[j])
                a[i][m] -= a[i][j] * ans[j]
        }
    }

    for (i in 0..<n) {
        var sum = 0.0
        for (j in 0..<m)
            sum += ans[j] * a[i][j]

        if (abs(sum - a[i][m]) > eps)
            return null
    }

    return ans
}

fun main() {
    val deps = HashMap<String, ArrayList<PosDep>>()
    val idx = HashMap<String, Int>()
    var m = 0

    fun registerId(id: String) {
        if (id in deps) return
        deps[id] = ArrayList()
        idx[id] = m++
    }

    while (true) {
        val s = readlnOrNull() ?: break
        val words = s.split(' ')
        val id = words[0]
        registerId(id)

        if (words[2] == "at") {
            val (x, y) = words[3].split(',').map(String::toInt)
            deps[id]!!.add(PosDep.Immediate(Pair(x, y)))
        } else if (words[2] == "between") {
            val a = words[3]
            val b = words[5]
            registerId(a)
            registerId(b)
            deps[id]!!.add(PosDep.Between(a, b))
        } else {
            assert(words[3] == "from")
            val (x, y) = words[2].split(',').map(String::toInt)
            val ref = words[4]
            registerId(ref)
            deps[id]!!.add(PosDep.From(ref, Pair(x, y)))
        }
    }

    val matX = ArrayList<DoubleArray>()
    val matY = ArrayList<DoubleArray>()

    for ((id, ds) in deps) {
        for (d in ds) {
            val eqX = DoubleArray(m + 1) { 0.0 }
            val eqY = DoubleArray(m + 1) { 0.0 }

            when (d) {
                is PosDep.Immediate -> {
                    eqX[idx[id]!!] = 1.0
                    eqX[m] = d.pos.first.toDouble()

                    eqY[idx[id]!!] = 1.0
                    eqY[m] = d.pos.second.toDouble()
                }

                is PosDep.From -> {
                    eqX[idx[id]!!] = 1.0
                    eqX[idx[d.ref]!!] = -1.0
                    eqX[m] = d.off.first.toDouble()

                    eqY[idx[id]!!] = 1.0
                    eqY[idx[d.ref]!!] = -1.0
                    eqY[m] = d.off.second.toDouble()
                }

                is PosDep.Between -> {
                    eqX[idx[id]!!] = 2.0
                    eqX[idx[d.a]!!] = -1.0
                    eqX[idx[d.b]!!] = -1.0

                    eqY[idx[id]!!] = 2.0
                    eqY[idx[d.a]!!] = -1.0
                    eqY[idx[d.b]!!] = -1.0
                }
            }

            matX.add(eqX)
            matY.add(eqY)
        }
    }

    val x = gauss(matX)!!
    val y = gauss(matY)!!
    println("${x[idx["X"]!!].toInt()},${y[idx["X"]!!].toInt()}")
}
