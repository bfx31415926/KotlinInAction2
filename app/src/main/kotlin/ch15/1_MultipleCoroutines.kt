package ch15

import kia2e.coroutines.log
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking
import kotlin.time.Duration.Companion.milliseconds
import kotlin.time.Duration.Companion.seconds

fun main() = runBlocking { // this: CoroutineScope <1>
        launch { // this: CoroutineScope <2>
            delay(1.seconds)
            launch {
                delay(250.milliseconds)
                log("Grandchild done")
            }
            log("Child 1 done!")
        }
        launch {
            delay(500.milliseconds)
            log("Child 2 done!")
        }
        log("Parent done!")
}
/*
0 [main @coroutine#1] Parent done!
519 [main @coroutine#3] Child 2 done!
1018 [main @coroutine#2] Child 1 done!
1279 [main @coroutine#4] Grandchild done
 */