package xyz.grazen.year2026

fun main() {
    var ans = 0

    while (true) {
        val s = readlnOrNull() ?: break
        if (s.isEmpty()) break

        fun valid(l: Int): Boolean {
            var pat = s.substring(0, l).toMutableList()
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
                ans += l
                break
            }
        }


    }

    println(ans)
}
