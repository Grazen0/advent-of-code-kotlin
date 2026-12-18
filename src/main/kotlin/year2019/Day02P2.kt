package xyz.grazen.year2019

import java.util.*
import kotlin.math.*

fun main() {
    val program = readln().split(",").map(String::toInt)
    for (noun in 0..99) {
        for (verb in 0..99) {
            val vm = IntcodeVM()
            vm.load(program)
            vm.write(1, noun)
            vm.write(2, verb)

            while (!vm.isHalted())
                vm.step()

            if (vm.read(0) == 19690720) {
                println(100 * noun + verb)
            }
        }
    }
}
