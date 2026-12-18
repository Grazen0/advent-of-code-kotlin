package xyz.grazen.year2019

import java.util.*
import kotlin.math.*

fun main() {
    val a = System.`in`.bufferedReader().readLines().map(String::toInt)
    println(a.sumOf { it / 3 - 2 })
}
