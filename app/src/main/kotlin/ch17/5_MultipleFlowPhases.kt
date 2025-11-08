package ch17

import kotlinx.coroutines.flow.*
import kotlinx.coroutines.runBlocking

suspend fun process(flow: Flow<Int>) {
    flow
        .onEmpty {
            println("Nothing - emitting default value!")
            emit(0)
        }
        .onStart {
            println("Starting!")
        }
        .onEach {
            println("On $it!")
        }
        .onCompletion {
            println("Done!")
        }
        .collect{
            println("(collect):On $it!")
        }
}

fun main() {
    runBlocking {
        process(flowOf(1, 2, 3))
        process(flowOf())
    }
}
/*
Starting!
On 1!
(collect):On 1!
On 2!
(collect):On 2!
On 3!
(collect):On 3!
Done!
Starting!
Nothing - emitting default value!
On 0!
(collect):On 0!
Done!
 */