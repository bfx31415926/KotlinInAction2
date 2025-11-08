package ch15

import kia2e.coroutines.log
import kotlinx.coroutines.async
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.runBlocking
import kotlinx.coroutines.launch
import kotlin.random.Random
import kotlin.time.Duration.Companion.milliseconds

suspend fun generateValue1(): Int {
    delay(500.milliseconds)
    return 9
}

suspend fun computeSum1() {
    runBlocking {
        log("Computing a sum...")
        launch {
            val a = async { log("a"); generateValue1() }
            val b = async { log("b"); generateValue1() }
            log("${a.await() + b.await()}")
        }
    }
}

fun main() = runBlocking {
    computeSum()
}

/*
0 [main] Computing a sum...
16 [main] a
20 [main] b
530 [main] 18
*/