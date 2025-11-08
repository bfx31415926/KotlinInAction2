package ch16

import kia2e.coroutines.log
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking

suspend fun randomNumbers4() { // <1>
    repeat(10) {
        coroutineScope {
            launch {
                log("inner")// <2>
            }
        }
    }
}

fun main() {
    runBlocking {
        log("BEGIN")
        randomNumbers4()
    }
}

/*

 */