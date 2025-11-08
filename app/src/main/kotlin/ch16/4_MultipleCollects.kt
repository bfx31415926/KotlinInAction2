package ch16

import kia2e.coroutines.log
import kotlinx.coroutines.delay
import kotlinx.coroutines.runBlocking
import kotlin.time.Duration.Companion.milliseconds

fun main() = runBlocking {
    letters.collect {
        log("(1) Collecting $it")
        delay(500.milliseconds)
    }
    letters.collect {
        log("(2) Collecting $it")
        delay(500.milliseconds)
    }
}
/*
0 [main @coroutine#1] Emitting A!
11 [main @coroutine#1] (1) Collecting A
727 [main @coroutine#1] Emitting B!
727 [main @coroutine#1] (1) Collecting B
1235 [main @coroutine#1] Emitting A!
1236 [main @coroutine#1] (2) Collecting A
1945 [main @coroutine#1] Emitting B!
1945 [main @coroutine#1] (2) Collecting B
 */