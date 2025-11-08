package ch05.my_page178

data class Person(
    val name: String,
    val age: Int
)

fun main() {
    val seb = Person("Sebastian", 26)
    val personsAgeFunction = Person::age
    println(personsAgeFunction(seb))
// 26
    val sebsAgeFunction = seb::age
    val other = {seb::age}
    println(sebsAgeFunction())
// 26
    val ageLambda1: () -> Int = { seb.age }
    val ageLambda2 = { seb.age }
    println("${ageLambda1()}")
    println("${ageLambda2()}")
// 26
}