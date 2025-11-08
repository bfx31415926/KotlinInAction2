package ch16

import kia2e.coroutines.log
import kotlinx.coroutines.*
import kotlinx.coroutines.flow.*
import kotlin.random.Random
import kotlin.time.Duration.Companion.milliseconds

suspend fun getRandomNumber(): Int {
    delay(500.milliseconds)
    return Random.nextInt()
}

val randomNumbers = channelFlow { // <1>
    repeat(10) {
        launch {
            send(getRandomNumber()) // <2>
        }
    }
}

fun main() = runBlocking {
    log("BEGIN")
    randomNumbers.collect {
        log(it)
    }
}

/*
0 [main @coroutine#1] BEGIN
552 [main @coroutine#1] 338245748
552 [main @coroutine#1] 1918518513
552 [main @coroutine#1] -1905935299
552 [main @coroutine#1] 1244467535
552 [main @coroutine#1] 1205525521
553 [main @coroutine#1] -1834575102
553 [main @coroutine#1] -550645365
553 [main @coroutine#1] -1559095031
553 [main @coroutine#1] -1165357058
553 [main @coroutine#1] 93372377

 Неясно, почему имя корутины везде одно и то же
 */