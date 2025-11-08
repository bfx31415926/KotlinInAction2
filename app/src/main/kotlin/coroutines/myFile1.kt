package coroutines

import kia2e.coroutines.log
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking

fun main(): Unit = runBlocking {
    val job1 = launch {
        for (k1 in 1..5) {
            log("k1=$k1")
            delay(500)
        }
    }
    val job2 = launch {
        for (k2 in 1..5) {
            log("k2=$k2")
            delay(500)
        }
    }
    val job3 = launch {
        for (k3 in 1..5) {
            log("k3=$k3")
            delay(500)
        }
    }
    val job4 = launch {
        for (k4 in 1..5) {
            log("k4=$k4")
            delay(500)
        }
    }
    for (k in 1..3){
        log("k=$k")
        delay(500)
    }
//    job1.join()
//    job2.join()
//    job3.join()
//    job4.join()
    log("END")
}
/*
0 [main] k=1
10 [main] k1=1
11 [main] k2=1
11 [main] k3=1
11 [main] k4=1
514 [main] k=2
514 [main] k1=2
514 [main] k2=2
515 [main] k3=2
515 [main] k4=2
1029 [main] k=3
1029 [main] k1=3
1030 [main] k2=3
1030 [main] k3=3
1030 [main] k4=3
1539 [main] k1=4
1539 [main] k2=4
1539 [main] k3=4
1540 [main] k4=4
2049 [main] k1=5
2049 [main] k2=5
2050 [main] k3=5
2050 [main] k4=5
2564 [main] END

Если же закомментировать все join,
то вывод "END" переместится в середину:

0 [main] k=1
12 [main] k1=1
12 [main] k2=1
12 [main] k3=1
12 [main] k4=1
513 [main] k=2
513 [main] k1=2
513 [main] k2=2
513 [main] k3=2
513 [main] k4=2
1026 [main] k=3
1026 [main] k1=3
1027 [main] k2=3
1027 [main] k3=3
1027 [main] k4=3
1537 [main] END
1542 [main] k1=4
1542 [main] k2=4
1542 [main] k3=4
1542 [main] k4=4
2047 [main] k1=5
2047 [main] k2=5
2047 [main] k3=5
2048 [main] k4=5
 */
