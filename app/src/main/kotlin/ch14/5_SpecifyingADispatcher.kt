package ch14

import kia2e.coroutines.log
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking

fun main() {
    runBlocking {
        log("Doing some work")
        launch(Dispatchers.Default) { // <1>
            log("Doing some background work")
        }
    }
}
/*
0 [main] Doing some work
11 [DefaultDispatcher-worker-1] Doing some background work
 */