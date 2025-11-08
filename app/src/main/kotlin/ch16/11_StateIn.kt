/*
В программу генерируется ровно последовательных 5 значений (0..4),
а потом собирается и выводится 10 значений,
из которых, сначала выводятся, естественно, 0 1 2 3 4,
а потом 5 раз выводится 4, т.к. генератор потока выдал всего пять числе.
 */
package ch16

import kia2e.coroutines.log
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.runBlocking
import kotlin.time.Duration.Companion.milliseconds

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlin.random.Random
import kotlin.random.nextInt

class InfiniteCounter {
    private var current = 0

    fun next(): Int {
        return current++
    }
}

fun getNumbers(): Flow<Int> {
    return flow {
        // Генерируем только 5 значений
        val ic = InfiniteCounter()
        repeat(5) {
            emit(ic.next())
            delay(100.milliseconds)
        }
    }
}

fun main() {
    runBlocking {
        val numbers = getNumbers()
        val numbersState = numbers.stateIn(this)
        for (k in 1 ..10) {
            log(numbersState.value)
            delay(100.milliseconds)
        }
    }
}