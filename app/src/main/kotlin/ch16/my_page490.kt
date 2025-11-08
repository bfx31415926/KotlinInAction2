/*
(Инвариант потока нарушен:
обнаружен выпуск элементов из другой корутины.
 FlowCollector не является потокобезопасным,
 и конкурентное производство элементов запрещено).
 */
package ch16

import kia2e.coroutines.log
import kotlinx.coroutines.*
import kotlinx.coroutines.flow.*

val randomNumbers2 = flow {
   coroutineScope {
       repeat(10) {
           launch { emit( getRandomNumber() ) }
       }
   }
}

fun main() = runBlocking {
    log("BEGIN")
    randomNumbers2.collect {
        log(it)
    }
}

/*
0 [main] BEGIN
Exception in thread "main" java.lang.IllegalStateException: Flow invariant is violated:
		Emission from another coroutine is detected.
 */