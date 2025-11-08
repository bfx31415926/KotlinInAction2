/*
Без job.cancel() программа зависает, т.к. корутина,
которая выполняет collect на switch.direction,
продолжает работать бесконечно.
Метод collect будет продолжать слушать изменения в MutableStateFlow,
и поскольку он не завершает свою работу,
программа не доходит до конца функции main.
Корутины с log("first_launch") и с log("middle_launch")
я вставил просто так
 */
package ch16

import kia2e.coroutines.log
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking
import kotlin.time.Duration.Companion.milliseconds

enum class Direction { LEFT, RIGHT }

class DirectionSelector {
    private val _direction = MutableStateFlow(Direction.LEFT)
    val direction = _direction.asStateFlow()

    fun turn(d: Direction) {
        _direction.update { d }
    }
}

fun main() = runBlocking {
    log(1)
    val switch = DirectionSelector()
    log(2)
    launch {
        log("first_launch")
    }
    log(22)
    val job: Job = launch {
        switch.direction.collect {
            log("Direction now $it")
        }
    }
    log(3)
    delay(200.milliseconds)
    log(4)
    switch.turn(Direction.RIGHT)
    log(5)
    launch {
        log("middle_launch")
    }
    log(55)
    delay(200.milliseconds)
    log(6)
    switch.turn(Direction.LEFT)
    log(7)
    delay(200.milliseconds)
    log(8)
    switch.turn(Direction.LEFT)
    log(9)
    job.cancel()
    delay(200.milliseconds)
    log("END")
}
