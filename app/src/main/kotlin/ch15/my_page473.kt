package ch15

import kia2e.coroutines.log
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking
import kotlin.time.Duration.Companion.milliseconds

suspend fun doCpuHeavyWork1(): Int {
    log("I'm doing work!")
    var counter = 0
    val startTime = System.currentTimeMillis()
    while (System.currentTimeMillis() < startTime + 500) {
        counter++
        delay(100.milliseconds)
    }
    return counter
}

fun main() {
    runBlocking {
        val myJob = launch {
            repeat(5) {
                doCpuHeavyWork1()
            }
        }
        delay(600.milliseconds)
        myJob.cancel()
    }
}
//Вывод будет таким, т.к. внутри oCpuHeavyWork() есть точка приостановки delay(100.milliseconds)
//0 [main @coroutine#2] I'm doing work!
//566 [main @coroutine#2] I'm doing work!