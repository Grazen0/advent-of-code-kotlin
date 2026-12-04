package xyz.grazen.year2026

fun main() {
    val s = System.`in`.bufferedReader().readLines().joinToString("")

    fun valid(l: Int): Boolean {
        val pat = s.substring(0, l).toMutableList()

        for ((i, c) in s.withIndex())
            if (c != '?' && pat[i % l] == '?')
                pat[i % l] = c

        for ((i, c) in s.withIndex()) {
            if (c != '?' && pat[i % l] != '?' && c != pat[i % l])
                return false
        }

        return true
    }

    for (l in 1..s.length) {
        if (valid(l)) {
            println(l)
            break
        }
    }
}
