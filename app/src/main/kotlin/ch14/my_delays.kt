package ch14

import kia2e.coroutines.log
import kotlinx.coroutines.delay
import kotlinx.coroutines.runBlocking
import kotlin.time.Duration.Companion.milliseconds

suspend fun doSomethingSlowly1() {
    delay(10000.milliseconds)
    log("doSomethingSlowly1 (задержка 10 сек) done")
}

suspend fun doSomethingSlowly2() {
    delay(5000.milliseconds)
    log("doSomethingSlowly2 (задержка 5 сек) done")
}

fun main() = runBlocking {
    log("main Перед вызовом doSomethingSlowly1()")
    doSomethingSlowly1()
    log("main Перед вызовом doSomethingSlowly2()")
    doSomethingSlowly2()
    log("main done")
}