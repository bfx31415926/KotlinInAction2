//Последовательное выполнение обычного холодного потока
package ch16

import kia2e.coroutines.log
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.*
import kotlin.random.Random
import kotlin.time.Duration.Companion.milliseconds

suspend fun getRandomNumber1(): Int {
    delay(500.milliseconds)
    return Random.nextInt()
}

val randomNumbers1 = flow {
    repeat(10) {
        emit(getRandomNumber1())
    }
}

fun main() = runBlocking {
    log("BEGIN")
    randomNumbers1.collect {
        log(it)
    }
}
/*
0 [main @coroutine#1] BEGIN
533 [main @coroutine#1] 1877597296
1039 [main @coroutine#1] 639322010
1551 [main @coroutine#1] 1712208606
2059 [main @coroutine#1] -630884874
2567 [main @coroutine#1] -2080022212
3080 [main @coroutine#1] -376685661
3587 [main @coroutine#1] 1756078286
4102 [main @coroutine#1] -1205451178
4616 [main @coroutine#1] -1096048475
5125 [main @coroutine#1] -344918160
 */