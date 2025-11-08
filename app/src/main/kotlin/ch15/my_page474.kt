package ch15

import kia2e.coroutines.log
import kotlinx.coroutines.*
import kotlin.time.Duration.Companion.milliseconds
import kotlinx.coroutines.delay


suspend fun doCpuHeavyWork2(): Int {
    log("I'm doing work!")
    var counter = 0
    val startTime = System.currentTimeMillis()
    while (System.currentTimeMillis() < startTime + 500) {
        counter++
    }
    return counter
}
fun main() {
    runBlocking {
        launch {
            repeat(3) {
                doCpuHeavyWork2()
            }
        }
        launch {
            repeat(3) {
                doCpuHeavyWork2()
            }
        }
    }
}

/*
0 [main @coroutine#2] I'm doing work!
507 [main @coroutine#2] I'm doing work!
1007 [main @coroutine#2] I'm doing work!
1507 [main @coroutine#3] I'm doing work!
2007 [main @coroutine#3] I'm doing work!
2507 [main @coroutine#3] I'm doing work!
 */