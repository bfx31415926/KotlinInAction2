package ch11
//import kotlin.math.max
import jdk.jfr.internal.instrument.JDKEvents.remove
import kotlin.comparisons.*
//fun <T: Comparable<T>> max(first: T, second: T): T {
//    return if (first > second) first else second
//}

fun main(){
    println(maxOf(45.0, 41.0, 100.0, 400.0, 600.0))
}