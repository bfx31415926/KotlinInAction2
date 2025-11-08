package ch15.extra

import kotlinx.coroutines.cancelAndJoin
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking
import kotlin.time.Duration.Companion.milliseconds

class DatabaseConnection : AutoCloseable {
    fun write(s: String) = println("writing $s!")
    override fun close() {
        println("Closing!")
    }
}

fun main() {
    runBlocking {
        val dbTask = launch {
            val db = DatabaseConnection()
            db.use {
                delay(500.milliseconds)
                it.write("I love coroutines!")
            }
        }
        delay(200.milliseconds)
        dbTask.cancel()
    }
    println("END")
}
/*
Closing!
END

Примечание: "I love coroutines!" напечататься не успело!
 */