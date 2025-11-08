package ch15

import kia2e.coroutines.log
import kotlinx.coroutines.*
import kotlin.time.Duration.Companion.milliseconds

class ComponentWithScope(dispatcher: CoroutineDispatcher = Dispatchers.Default) {

    private val scope = CoroutineScope(dispatcher + SupervisorJob())

    fun start() {
        log("Starting!")
        scope.launch {
            while (true) {
                delay(500.milliseconds)
                log("Component working!")
            }
        }
        scope.launch {
            log("Doing a one-off task...")
            delay(500.milliseconds)
            log("Task done!")
        }
    }

    fun stop() {
        log("Stopping!")
        scope.cancel()
    }
}

fun main() {
    val c = ComponentWithScope()
    c.start()
    Thread.sleep(2000)
    c.stop()
}
/*
0 [main] Starting!
30 [DefaultDispatcher-worker-2 @coroutine#2] Doing a one-off task...
536 [DefaultDispatcher-worker-1 @coroutine#1] Component working!
536 [DefaultDispatcher-worker-2 @coroutine#2] Task done!
1041 [DefaultDispatcher-worker-2 @coroutine#1] Component working!
1553 [DefaultDispatcher-worker-2 @coroutine#1] Component working!
2026 [main] Stopping!
 */