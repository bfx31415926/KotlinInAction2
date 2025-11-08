// Посмотрите сначала на my_yield1.kt
package ch15
import kotlinx.coroutines.*
import java.util.concurrent.atomic.AtomicInteger

class Yield1() {
    val current = AtomicInteger(0)
    val threshold = 1000
    private lateinit var evenNumberPrinterJob: Job
    private lateinit var oddNumberPrinterJob: Job

    fun numberPrinter() = runBlocking {
        evenNumberPrinterJob = launch {
            while (current.get() < threshold) {
                if (current.get() % 2 == 0) {
                    println("${current.get()} is even")
                    current.incrementAndGet()
                }
                delay(1)
                yield()
            }
        }

        oddNumberPrinterJob = launch {
            while (current.get() < threshold) {
                if (current.get() % 2 != 0) {
                    println("${current.get()} is odd")
                    current.incrementAndGet()
                }
                delay(1)
                yield()
            }
        }
        delay(100)
        evenNumberPrinterJob.cancel()
        oddNumberPrinterJob.cancel()
    }

}

suspend fun main() {
    val client = Yield1()
    client.numberPrinter()
    println("Printing stopped.")
}
