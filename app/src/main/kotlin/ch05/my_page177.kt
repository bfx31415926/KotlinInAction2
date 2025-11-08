package ch05.my_page177
data class Person(
    val name: String,
    val age: Int
)

fun main() {
    val people = listOf(Person("Ivan", 15), Person("Anna", 14))
    val oldest1 = people.maxByOrNull(Person::age)
    val oldest2 = people.maxByOrNull { person: Person -> person.age }
    val oldest3 = people.maxByOrNull { it.age }
    println( "oldest1 = $oldest1 oldest2 = $oldest2 oldest3 = $oldest3" )
}
