package ch18

import kotlinx.coroutines.flow.*
import kotlinx.coroutines.*
import kotlin.random.Random
class CommunicationException : Exception("Communication failed!")
val unreliableFlow = flow {
    println("Starting the flow!")
    repeat(10) { number ->
        if (Random.nextDouble() < 0.1) throw CommunicationException()
        emit(number)
    }
}

fun main() = runBlocking {
    unreliableFlow
        .retry(5) { cause ->
            println("\nHandled: $cause")
            cause is CommunicationException
        }
        .collect { number ->
            print("$number ")
        }
}
/*
Starting the flow!
0 1 2 3 4 5 6 7
Handled: CommunicationException: Communication failed!
Starting the flow!
0 1 2
Handled: CommunicationException: Communication failed!
Starting the flow!
0 1 2 3
Handled: CommunicationException: Communication failed!
Starting the flow!
0 1
Handled: CommunicationException: Communication failed!
Starting the flow!
0 1 2 3 4
Handled: CommunicationException: Communication failed!
Starting the flow!
0 1 2 3 4 5 6 7 8 9
 */