package ch15

import kotlinx.coroutines.*

fun main() = runBlocking {
    val job = launch {
        for (i in 1..5) {
            // Проверяем, активна ли корутина
            ensureActive()
            println("Работаю $i")
            delay(1000L) // Имитация длительной работы
        }
    }

    delay(2500L) // Ждем 2.5 секунды
    println("Отмена корутины")
    job.cancelAndJoin() // Отменяем корутину
    println("Корутина отменена")
}
