package ch15

import kia2e.coroutines.log
import kotlinx.coroutines.CoroutineName
import kotlinx.coroutines.job
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking


fun main() = runBlocking(CoroutineName("A")) {
    log("A's job: ${coroutineContext.job}")
    launch(CoroutineName("B")) {
        log("B's job: ${coroutineContext.job}")
        log("B's parent: ${coroutineContext.job.parent}")
    }
    log("A's children: ${coroutineContext.job.children.toList()}")
}
/*
0 [main @A#1] A's job: "A#1":BlockingCoroutine{Active}@d70c109
17 [main @A#1] A's children: ["B#2":StandaloneCoroutine{Active}@d041cf]
19 [main @B#2] B's job: "B#2":StandaloneCoroutine{Active}@d041cf
19 [main @B#2] B's parent: "A#1":BlockingCoroutine{Completing}@d70c109
 */