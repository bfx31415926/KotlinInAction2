//Если закомментировать обе yield(), то прога глухо зависнет
package ch15

import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking
import kotlinx.coroutines.yield
import java.util.concurrent.atomic.AtomicInteger

class Yield(){
    val current = AtomicInteger(0)
    val threshold = 10
    fun numberPrinter() = runBlocking {
        val evenNumberPrinter = launch {
            while (current.get() < threshold) {
                if (current.get() % 2 == 0) {
                    println("$current is even")
                    current.incrementAndGet()
                }
                yield()
            }
        }

        val oddNumberPrinter = launch {
            while (current.get() < threshold) {
                if (current.get() % 2 != 0) {
                    println("$current is odd")
                    current.incrementAndGet()
                }
                yield()
            }
        }
    }
}

fun main(){
    val client = Yield();
    client.numberPrinter()
}
/*
0 is even
1 is odd
2 is even
3 is odd
4 is even
5 is odd
6 is even
7 is odd
8 is even
9 is odd
 */