package ch17

import ch16.querySensor
import kia2e.coroutines.log
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.take
import kotlinx.coroutines.runBlocking
import kotlin.time.Duration.Companion.milliseconds

fun getTemperatures(): Flow<Int> {
    return flow {
        while (true) {
            emit(querySensor())
            delay(500.milliseconds)
        }
    }
}


fun main() = runBlocking {
    val temps = getTemperatures()
    temps
        .take(5)
        .collect {
            log(it)
        }
}
/*
0 [main @coroutine#1] 18
530 [main @coroutine#1] 0
1043 [main @coroutine#1] 30
1551 [main @coroutine#1] 2
2067 [main @coroutine#1] 18
 */