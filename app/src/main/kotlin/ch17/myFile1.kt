package ch17

import kia2e.coroutines.log
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking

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
        uppercasedNames.collect { log(1)
                                log(it) }
        launch {
            uppercasedNames.collect { log(2)
                log(it) }
        }
    }
}
/*
0 [main @coroutine#1] 1
7 [main @coroutine#1] JO
1026 [main @coroutine#1] 1
1026 [main @coroutine#1] MAY
2029 [main @coroutine#1] 1
2029 [main @coroutine#1] SUE
2035 [main @coroutine#2] 2
2035 [main @coroutine#2] JO
3038 [main @coroutine#2] 2
3038 [main @coroutine#2] MAY
4047 [main @coroutine#2] 2
4047 [main @coroutine#2] SUE
 */