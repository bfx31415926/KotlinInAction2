package ch17

import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking

fun main() {
    runBlocking {
        val temperature = getTemperatures().first()
        println(temperature)
    }
}