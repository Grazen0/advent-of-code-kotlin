package xyz.grazen.year2026

fun main() {
    val chars = "roygbv"

    val m = IntArray(26)
    for ((i, c) in chars.withIndex())
        m[c - 'a'] = i

    var s = readln()
    val f = IntArray(chars.length)
    for (c in s)
        ++f[m[c - 'a']]


    fun dist(a: Int, b: Int): Int {
        if (a == b)
            return chars.length

        return ((b - a) % chars.length + chars.length) % chars.length
    }

    var cur = 0
    var ans = 0

    while (true) {
        val dst = chars.indices.maxBy { if (f[it] == 0) 0 else dist(cur, it) }
        if (f[dst] == 0) break

        --f[dst]
        ans += dist(cur, dst)
        cur = dst
    }

    println(ans)
}
