package ch15

import kia2e.coroutines.log
import kotlinx.coroutines.CoroutineName
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking

fun main() {
    runBlocking(Dispatchers.Default) {
        log(coroutineContext)
        launch {
            log(coroutineContext)
            launch(Dispatchers.IO + CoroutineName("mine")) {
                log(coroutineContext)
            }
        }
    }
}
/*
0 [DefaultDispatcher-worker-1 @coroutine#1] [CoroutineId(1), "coroutine#1":BlockingCoroutine{Active}@1b93361f, Dispatchers.Default]
12 [DefaultDispatcher-worker-1 @coroutine#2] [CoroutineId(2), "coroutine#2":StandaloneCoroutine{Active}@7af33aa8, Dispatchers.Default]
14 [DefaultDispatcher-worker-1 @mine#3] [CoroutineName(mine), CoroutineId(3), "mine#3":StandaloneCoroutine{Active}@48e9ee87, Dispatchers.IO]
 */