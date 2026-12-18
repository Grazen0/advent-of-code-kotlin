package xyz.grazen.year2019

import java.util.*
import kotlin.math.*

fun main() {
    val program = readln().split(",").map(String::toInt)
    val vm = IntcodeVM()
    vm.load(program)
    vm.write(1, 12)
    vm.write(2, 2)

    while (!vm.isHalted())
        vm.step()

    println(vm.read(0))
}
