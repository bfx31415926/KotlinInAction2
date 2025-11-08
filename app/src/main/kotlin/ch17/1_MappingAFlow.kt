package ch17

import kia2e.coroutines.log
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.runBlocking
import kotlinx.coroutines.delay

fun main() {
    val names = flow {
        emit("Jo")
        delay(1000)
        emit("May")
        delay(1000)
        emit("Sue")
    }
    val uppercasedNames = names.map {
        it.uppercase()
    }
    runBlocking {
        uppercasedNames.collect { log(it) }
    }
}
/*
0 [main @coroutine#1] JO
1021 [main @coroutine#1] MAY
2027 [main @coroutine#1] SUE
 */