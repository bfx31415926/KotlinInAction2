package ch15

import kia2e.coroutines.log
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking
import kotlin.time.Duration.Companion.milliseconds

suspend fun doCpuHeavyWork(): Int {
    log("I'm doing work!")
    var counter = 0
    val startTime = System.currentTimeMillis()
    while (System.currentTimeMillis() < startTime + 500) {
        counter++ // <1>
    }
    return counter
}

fun main() {
    runBlocking {
        val myJob = launch {
            repeat(5) {
                doCpuHeavyWork()
            }
        }
        delay(600.milliseconds)
        myJob.cancel()
    }
}
//Вывод будет таким, т.к. внутри oCpuHeavyWork() нет точек приостановки
//0 [main @coroutine#2] I'm doing work!
//508 [main @coroutine#2] I'm doing work!
//1008 [main @coroutine#2] I'm doing work!
//1508 [main @coroutine#2] I'm doing work!
//2008 [main @coroutine#2] I'm doing work!