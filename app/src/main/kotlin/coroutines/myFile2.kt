package coroutines

import kia2e.coroutines.log
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking

fun main(): Unit = runBlocking {
    val job1 = launch {
        for (k1 in 1..10) {
            log("k1=$k1")
            delay(500)
        }
    }
    for (k in 1..5) {
        log("k=$k")
        delay(500)
    }
    val job2 = launch {
        for (k2 in 1..10) {
            log("k2=$k2")
            delay(500)
        }
    }
    log("END")
}
/*
 */
