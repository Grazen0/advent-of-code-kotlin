package xyz.grazen.year2026

fun main() {
    val chars = "roygbv"

    val m = IntArray(26)
    for ((i, c) in chars.withIndex())
        m[c - 'a'] = i

    var s = readln()

    var cur = 0
    var ans = 0

    for (c in s) {
        val dst = m[c - 'a']
        if (cur == dst) {
            ans += chars.length
        } else {
            ans += ((dst - cur) % chars.length + chars.length) % chars.length
            cur = dst
        }
    }

    println(ans)
}
