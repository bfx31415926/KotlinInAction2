package ch17

import kia2e.coroutines.log
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.buffer
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.runBlocking
import kotlin.time.Duration.Companion.milliseconds
import kotlin.time.Duration.Companion.seconds

fun getAllUserIds1(): Flow<Int> {
    return flow {
        repeat(3) {
            delay(200.milliseconds) // Database latency
            log("Emitting!")
            emit(it)
        }
    }
}

suspend fun getProfileFromNetwork1(id: Int): String {
    delay(2.seconds) // Network latency
    return "Profile[$id]"
}

fun main() {
    val ids = getAllUserIds1()
    runBlocking {
        ids
            .map { getProfileFromNetwork1(it) }
            .collect { log("Got $it") }
    }
}
/*
 */