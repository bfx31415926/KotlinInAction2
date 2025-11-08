package ch16

import kia2e.coroutines.log
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking
import kotlin.random.Random
import kotlin.random.nextInt
import kotlin.time.Duration.Companion.milliseconds

class RadioStation1 {
    private val _messageFlow = MutableSharedFlow<Int>() // <1>
    val messageFlow = _messageFlow.asSharedFlow() // <2>

    fun beginBroadcasting(scope: CoroutineScope) {
        scope.launch {
            while (true) {
                delay(200.milliseconds)
                val number = Random.nextInt(0..10)
                log("Emitting $number!")
                _messageFlow.emit(number) // <3>
            }
        }
    }
}

fun main(): Unit = runBlocking {
    val radioStation1 = RadioStation1()
    radioStation1.beginBroadcasting(this)
    delay(300.milliseconds) // Запускаем оба коллектора одновременно
    launch {
        radioStation1.messageFlow.collect {
            log("A collecting $it!")
        }
    }

    launch {
        radioStation1.messageFlow.collect {
            log("B collecting $it!")
        }
    }
}
/*
0 [main @coroutine#2] Emitting 6!
225 [main @coroutine#2] Emitting 3!
226 [main @coroutine#3] A collecting 3!
227 [main @coroutine#4] B collecting 3!
431 [main @coroutine#2] Emitting 5!
431 [main @coroutine#3] A collecting 5!
431 [main @coroutine#4] B collecting 5!
634 [main @coroutine#2] Emitting 9!
634 [main @coroutine#3] A collecting 9!
634 [main @coroutine#4] B collecting 9!
......
......
Пока не прерву программу ...
 */