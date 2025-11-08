import kotlinx.coroutines.*
import kotlin.test.*
import kotlinx.coroutines.test.*

class BadTest {
    @Test
    fun testDelay() = runTest {
        var x = 0
        launch {
            x++
        }
        launch {
            x++
        }
        assertEquals(2, x)
    }
}
/*
Тест не пройдет!
 */