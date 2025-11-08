package ch14

import kia2e.coroutines.log
import kotlinx.coroutines.*

data class Client( val name: String)

fun main(): Unit = runBlocking {
    launch {
        // Запускаем корутину для выполнения сетевого запроса
        log("BEGIN")
        val result = fetchData()
        log("Полученные данные: $result")

        val result1 = fetchData1()
        log("Полученные данные клиента: $result1")
    }
}

// Функция для выполнения сетевого запроса
suspend fun fetchData(): String {
    return withContext(Dispatchers.IO) {
        // Здесь мы имитируем сетевой запрос
        delay(5000) // Имитация задержки
        "Данные с сервера"
    }.also {
        // Этот код выполнится после завершения withContext и вернёт управление в корутину
        log("Сетевой запрос завершен")
    }
}

suspend fun fetchData1(): Client {
    return withContext(Dispatchers.IO) {
        // Здесь мы имитируем сетевой запрос
        delay(4000) // Имитация задержки
        Client("Alex")
    }.also {
        // Этот код выполнится после завершения withContext и вернёт управление в корутину
        val list = listOf( it )
        log("Сетевой запрос=2 завершен, list = $list")
    }
}
/*
0 [main @coroutine#2] BEGIN
5021 [main @coroutine#2] Сетевой запрос завершен
5022 [main @coroutine#2] Полученные данные: Данные с сервера
9048 [main @coroutine#2] Сетевой запрос=2 завершен, list = [Client(name=Alex)]
9049 [main @coroutine#2] Полученные данные клиента: Client(name=Alex)
 */
