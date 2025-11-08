import kotlinx.coroutines.*
import kotlin.test.*
import kotlinx.coroutines.test.*
import kotlin.time.Duration.Companion.milliseconds
import kotlin.time.Duration.Companion.seconds

class MyClass {
    @OptIn(ExperimentalCoroutinesApi::class)//??????
    @Test
    fun testDelay() = runTest {
        var x = 0
        launch {
            delay(500.milliseconds)
            x++
        }
        launch {
            delay(1.seconds)
            x++
        }
        println(currentTime) // 0
        delay(600.milliseconds)
        assertEquals(1, x)
        println(currentTime) // 600
        delay(500.milliseconds)
        assertEquals(2, x)
        println(currentTime) // 1100
   }
}
/*
0
600
1100
 */