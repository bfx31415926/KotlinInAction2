package ch06

data class Person(val name: String, val age: Int?)

fun main(){
    val people = listOf(Person("Alice", 29), Person("Bob", null))
    val maxAge = people.maxOfOrNull { it.age ?:0 } ?:0
    println( people.filter { it.age == maxAge } )
}