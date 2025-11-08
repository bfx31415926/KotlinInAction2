import kotlinx.coroutines.*
import kotlinx.coroutines.test.*
import kotlin.test.*
import kotlin.time.Duration.Companion.seconds

class PlaygroundTest {
    @Test
    fun testDelay() = runTest {
        val startTime = System.currentTimeMillis()
        delay(20.seconds)
        println("END OF TEST")
        println(System.currentTimeMillis() - startTime)
    }
}
/*
 END OF TEST
 2
 */
