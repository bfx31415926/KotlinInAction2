package ch06.ex1_1_6_RemovingAndTransformingElementsFilterAndMap5

fun main() {
    val numbers = mapOf(0 to "zero", 1 to "one")
    val numbers1 = numbers.mapValues { it.value.uppercase() }
    println( "numbers = $numbers")
    println( "numbers1 = $numbers1")
}
