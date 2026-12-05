package xyz.grazen.year2026

import java.util.TreeSet

fun main() {
    val btns = readln().split(" ").map { parseBtn(it) }

    val nums = TreeSet<Int>()
    var q = ArrayDeque<Int>()
    q.addLast(0)

    while (!q.isEmpty()) {
        val x = q.removeFirst()

        if (x >= 10000 || x in nums) continue
        nums.add(x)

        for (btn in btns) {
            val y = when (btn) {
                is Button.Append -> 10 * x + btn.d
                is Button.Mul -> x * btn.d
                is Button.Div -> x / btn.d
                is Button.Oct -> x.toString(8).toInt()
                is Button.Bksp -> x / 10
                is Button.Replace -> x.toString().replace(btn.a.digitToChar(), btn.b.digitToChar()).toInt()

            }

            q.addLast(y)
        }
    }

    println(nums.sum())
}
