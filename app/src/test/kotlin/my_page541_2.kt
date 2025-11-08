import kotlinx.coroutines.*
import kotlin.test.*
import kotlinx.coroutines.test.*
import kotlin.time.Duration.Companion.milliseconds

class MyClass1 {
    @OptIn(ExperimentalCoroutinesApi::class)
    @Test
    fun testDelay() = runTest {
        var x = 0
        launch {
            x++
            launch {
                x++
            }
        }
        launch {
            delay(200.milliseconds)
            x++
        }
        runCurrent()
        assertEquals(2, x)
        advanceUntilIdle()
        assertEquals(3, x)
    }
}
