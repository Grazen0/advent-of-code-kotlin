package xyz.grazen.year2018

import java.util.*
import kotlin.math.*

fun main() {
    val s = readln()

    val st = ArrayList<Char>()

    fun match(a: Char, b: Char): Boolean {
        return a.code == b.code + ('A'.code - 'a'.code) || b.code == a.code + ('A'.code - 'a'.code)
    }

    for (c in s) {
        st.add(c)
        while (st.size > 1 && match(st[st.size - 1], st[st.size - 2])) {
            st.removeLast()
            st.removeLast()
        }
    }

    println(st.size)
}
