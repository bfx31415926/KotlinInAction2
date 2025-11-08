package ch14

import kia2e.coroutines.log
import kotlinx.coroutines.CoroutineName
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.runBlocking
import kotlin.coroutines.coroutineContext

suspend fun introspect() {
    log(coroutineContext)
}

fun main() {
    runBlocking {
        introspect()
    }

    runBlocking(Dispatchers.IO + CoroutineName("Coolroutine")) {
        introspect()
    }
}
/*
0 [main] [BlockingCoroutine{Active}@1c2c22f3, BlockingEventLoop@18e8568]
15 [DefaultDispatcher-worker-1] [CoroutineName(Coolroutine), BlockingCoroutine{Active}@5d99f909, Dispatchers.IO]
 */