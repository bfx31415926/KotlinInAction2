/*
Этот код немедленно завершается,
поскольку использование GlobalScope нарушает иерархию,
обычно устанавливаемую автоматически при использовании
структурированной конкурентности.
Корутины со 2-й по 4-ю были запущены таким образом,
что связанная с runBlocking корутина 1 перестает быть родительской.
Поэтому у нее нет требующих ожидания потомков, и программа завершается преждевременно.
 */
package ch15

import kia2e.coroutines.log
import kotlinx.coroutines.GlobalScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking
import kotlin.time.Duration.Companion.milliseconds
import kotlin.time.Duration.Companion.seconds

fun main() {
    runBlocking { // this: CoroutineScope <1>
        GlobalScope.launch { // this: CoroutineScope <2>
            delay(1.seconds)
            launch {
                delay(250.milliseconds)
                log("Grandchild done")
            }
            log("Child 1 done!")
        }
        GlobalScope.launch {
            delay(500.milliseconds)
            log("Child 2 done!")
        }
        log("Parent done!")
    }
}
/*
0 [main] Parent done!
 */