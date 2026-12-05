package xyz.grazen.year2026

import java.util.TreeSet

sealed class Button {
    data class Append(val d: Int) : Button()
    data class Mul(val d: Int) : Button()
    data class Div(val d: Int) : Button()
    data class Replace(val a: Int, val b: Int) : Button()
    data object Oct : Button()
    data object Bksp : Button()
}


fun parseBtn(s: String): Button {
    assert(s[0] == '[')
    assert(s.last() == ']')

    if (s.length == 3) return Button.Append(s.substring(1, 2).toInt())
    if (s[1] == '*') return Button.Mul(s.substring(2, 3).toInt())
    if (s[1] == '/') return Button.Div(s.substring(2, 3).toInt())
    if (s[2] == '-') return Button.Replace(s.substring(1, 2).toInt(), s.substring(4, 5).toInt())
    if (s == "[oct]") return Button.Oct
    if (s == "[bksp]") return Button.Bksp

    throw RuntimeException("failed to parse (s = $s)")
}

fun main() {
    val btns = readln().split(" ").map { parseBtn(it) }
    val nums = TreeSet<Int>()

    fun dfs(x: Int, n: Int) {
        nums.add(x)
        if (n == 3) return

        for (btn in btns) {
            val y = when (btn) {
                is Button.Append -> 10 * x + btn.d
                is Button.Mul -> x * btn.d
                is Button.Div -> x / btn.d
                is Button.Oct -> x.toString(8).toInt()
                is Button.Bksp -> x / 10
                is Button.Replace -> x.toString().replace(btn.a.digitToChar(), btn.b.digitToChar()).toInt()

            }

            dfs(y, n + 1)
        }
    }

    dfs(0, 0)
    println(nums.sum())
}
