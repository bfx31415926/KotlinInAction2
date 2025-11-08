package ch15.sub

import kia2e.coroutines.log
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking
import kotlinx.coroutines.yield

suspend fun doCpuHeavyWork(): Int {
    log("I'm doing work!")
    var counter = 0
    val startTime = System.currentTimeMillis()
    while (System.currentTimeMillis() < startTime + 500) {
        counter++
        yield()
    }
    return counter
}

fun main() {
    runBlocking {
        launch {
            repeat(3) {
                doCpuHeavyWork()
            }
        }
        launch {
            repeat(3) {
                doCpuHeavyWork()
            }
        }
    }
}
/*
0 [main @coroutine#2] I'm doing work!
10 [main @coroutine#3] I'm doing work!
510 [main @coroutine#3] I'm doing work!
510 [main @coroutine#2] I'm doing work!
1010 [main @coroutine#3] I'm doing work!
1010 [main @coroutine#2] I'm doing work!
 */