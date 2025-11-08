package ch16

import kia2e.coroutines.log
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.shareIn
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking
import kotlin.random.Random
import kotlin.random.nextInt
import kotlin.time.Duration.Companion.milliseconds

fun querySensor1(): Int = Random.nextInt(-10..30)

fun getTemperatures1(): Flow<Int> {
    return flow {
        while (true) {
            emit(querySensor1())
            delay(500.milliseconds)
        }
    }
}

fun celsiusToFahrenheit1(celsius: Int) =
    celsius * 9.0 / 5.0 + 32.0

fun main() {
    val temps = getTemperatures1()
    runBlocking {
        val sharedTemps = temps.shareIn(this, SharingStarted.Lazily)
        launch {
            sharedTemps.collect {
                log("$it Celsius")
            }
        }
        launch {
            sharedTemps.collect {
                log("${celsiusToFahrenheit1(it)} Fahrenheit")
            }
        }
    }
}
/*
0 [main @coroutine#3] 19 Celsius
8 [main @coroutine#4] 66.2 Fahrenheit
506 [main @coroutine#3] 30 Celsius
506 [main @coroutine#4] 86.0 Fahrenheit
1008 [main @coroutine#3] -1 Celsius
1009 [main @coroutine#4] 30.2 Fahrenheit
1521 [main @coroutine#3] 20 Celsius
1521 [main @coroutine#4] 68.0 Fahrenheit
2035 [main @coroutine#3] 4 Celsius
2035 [main @coroutine#4] 39.2 Fahrenheit
2548 [main @coroutine#3] 16 Celsius
2549 [main @coroutine#4] 60.8 Fahrenheit
3062 [main @coroutine#3] 11 Celsius
3062 [main @coroutine#4] 51.8 Fahrenheit
 ......
......
Пока не прерву программу ...
*/