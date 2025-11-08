package ch17

import kia2e.coroutines.log
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.conflate
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.runBlocking
import kotlin.time.Duration.Companion.seconds

fun main() {
    runBlocking {
        val temps = getTemperatures()
        temps
            .onEach {
                log("Read $it from sensor")
            }
            .conflate()
            .collect {
                log("Collected $it")
                delay(1.seconds)
            }
    }
}
/*
0 [main @coroutine#2] Read 4 from sensor
12 [main @coroutine#1] Collected 4
523 [main @coroutine#2] Read 18 from sensor
1024 [main @coroutine#1] Collected 18
1025 [main @coroutine#2] Read -8 from sensor
1535 [main @coroutine#2] Read 18 from sensor
2030 [main @coroutine#1] Collected 18
2045 [main @coroutine#2] Read -10 from sensor
2555 [main @coroutine#2] Read 7 from sensor
3039 [main @coroutine#1] Collected 7
......
......
Пока не прерву программу ...
 */