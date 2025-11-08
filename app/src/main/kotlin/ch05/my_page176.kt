package ch05

fun main() {
    var counter = 0
    val inc = run{ ++counter }
    println( "counter = $counter inc = $inc" )
}