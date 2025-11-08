/*
Это пример того, как не нужно оформлять fun increment()
Если вместо _counter.value++ написать _counter.update { it + 1 },
то ни одна операция инкремента не будет потеряна
 */
package ch16

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking

class ViewCounter {
    private val _counter = MutableStateFlow(0)
    val counter = _counter.asStateFlow()

    fun increment() {
        _counter.value++
//        _counter.update { it + 1 }
    }
}

fun main() {
    val vc = ViewCounter()
    runBlocking(Dispatchers.Default) {
        repeat(10_000) {
            launch { vc.increment() }
        }
    }
    println(vc.counter.value)
}

/*
В случае _counter.value++ может быть выведено любое число < 10_000
В случае же _counter.update { it + 1 } будет выведено строго 10000 !
 */
