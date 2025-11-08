package ch15

import kia2e.coroutines.log
import kotlinx.coroutines.*

suspend fun f() {
    val scope = CoroutineScope(Dispatchers.Default)
    val sum = with(scope) {
        async { 10 }.await() + async { 20 }.await()
    }
    log ("sum = $sum")
}
fun main() = runBlocking {
        f()
}
/*
0 [main] sum = 30
 */