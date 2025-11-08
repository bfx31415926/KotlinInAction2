package coroutines

import kotlinx.coroutines.*

fun main() = runBlocking {
    // Создаем два Deferred результата
    val deferred1 = async {
        delay(1000) // Имитация долгой работы
        println("Result from async 1")
        42 // Возвращаемое значение
    }

    val deferred2 = async {
        delay(500) // Имитация более быстрой работы
        println("Result from async 2")
        24 // Возвращаемое значение
    }

    println("Waiting for results...")

    val result1 = deferred1.await() // Приостанавливает текущую корутину до получения результата
    println("After deferred1.await()")
    val result2 = deferred2.await() // Приостанавливает текущую корутину до получения результата

    println("Results: $result1 and $result2")
}
/* Вывод:
Waiting for results...
Result from async 2
Result from async 1
After deferred1.await()
Results: 42 and 24
 */