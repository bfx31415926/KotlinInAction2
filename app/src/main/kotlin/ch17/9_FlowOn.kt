package ch17

import kia2e.coroutines.log
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.collect
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.runBlocking

fun main() {
    runBlocking {
        flowOf(1,2,3,4,5)
            .onEach { log("A:$it") }
            .flowOn(Dispatchers.Default)
            .onEach { log("B:$it") }
            .flowOn(Dispatchers.IO)
            .onEach { log("C:$it") }
            .collect()
    }
}
/*
0 [DefaultDispatcher-worker-3 @coroutine#3] A:1
7 [DefaultDispatcher-worker-3 @coroutine#3] A:2
8 [DefaultDispatcher-worker-3 @coroutine#3] A:3
8 [DefaultDispatcher-worker-3 @coroutine#3] A:4
8 [DefaultDispatcher-worker-3 @coroutine#3] A:5
9 [DefaultDispatcher-worker-1 @coroutine#2] B:1
10 [DefaultDispatcher-worker-1 @coroutine#2] B:2
10 [main @coroutine#1] C:1
10 [main @coroutine#1] C:2
10 [DefaultDispatcher-worker-1 @coroutine#2] B:3
10 [DefaultDispatcher-worker-1 @coroutine#2] B:4
10 [main @coroutine#1] C:3
10 [DefaultDispatcher-worker-1 @coroutine#2] B:5
10 [main @coroutine#1] C:4
11 [main @coroutine#1] C:5
 */