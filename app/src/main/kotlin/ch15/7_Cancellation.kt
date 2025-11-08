package ch15

import kia2e.coroutines.log
import kotlinx.coroutines.async
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking
import kotlin.time.Duration.Companion.milliseconds

fun main() {
    runBlocking {
        val launchedJob = launch { // <1>
            log("I'm launched!")
            delay(1000.milliseconds)
            log("launch done!")
        }
        val asyncDeferred = async { // <2>
            log("I'm async")
            delay(1000.milliseconds)
            log("async done!")
        }
        delay(200.milliseconds)
        log("Before Cancel")
        launchedJob.cancel() // <3>
        asyncDeferred.cancel() // <3>
        log("After Cancel")
    }
}