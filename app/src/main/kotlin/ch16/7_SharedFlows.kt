/*
Из-за того, что delay(600) > delay(500) подписчик не дополучит первого значения.
Но если в коде всместо:
private val _messageFlow = MutableSharedFlow<Int>()
прописать, например:
private val _messageFlow = MutableSharedFlow<Int>(replay = 1) {или > 1},то подписчик получит все, что пропустил
 */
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

class RadioStation {
    private val _messageFlow = MutableSharedFlow<Int>()
    val messageFlow = _messageFlow.asSharedFlow()

    fun beginBroadcasting(scope: CoroutineScope) {
        scope.launch {
            while (true) {
                delay(500.milliseconds)
                val number = Random.nextInt(0..10)
                log("Emitting $number!")
                _messageFlow.emit(number)
            }
        }
    }
}

fun main(): Unit = runBlocking {
    val radioStation = RadioStation()
    radioStation.beginBroadcasting(this)
    delay(600.milliseconds)
    radioStation.messageFlow.collect {
        log("A collecting $it!")
    }
}
/*
0 [main @coroutine#2] Emitting 8!
510 [main @coroutine#2] Emitting 3!
515 [main @coroutine#1] A collecting 3!
1024 [main @coroutine#2] Emitting 1!
1025 [main @coroutine#1] A collecting 1!
1538 [main @coroutine#2] Emitting 4!
1539 [main @coroutine#1] A collecting 4!
2050 [main @coroutine#2] Emitting 4!
2050 [main @coroutine#1] A collecting 4!
2561 [main @coroutine#2] Emitting 7!
2561 [main @coroutine#1] A collecting 7!
3075 [main @coroutine#2] Emitting 7!
3075 [main @coroutine#1] A collecting 7!
3575 [main @coroutine#2] Emitting 8!
3575 [main @coroutine#1] A collecting 8!
......
......
Пока не прерву программу ...
 */