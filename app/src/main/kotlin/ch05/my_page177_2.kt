package ch05.my_page177_2

data class Person(
    val name: String,
    val age: Int
)

fun sendEmail( person: Person, message: String ){
    println("${person.name} sends email = $message")
}

fun Person.isAdult() = age >= 21

fun main() {
    val action = { person: Person, message: String ->
        sendEmail(person, message)
    }
    val nextAction = ::sendEmail
    action(Person("a", 1), "mess")
    nextAction(Person("a", 1), "mess")

    val createPerson = ::Person
    val p = createPerson("Alice", 29)
    println(p)

    val people = listOf(Person("A", 1),
                        Person("B", 21),
                        Person("C", 41))
    val predicate = Person::isAdult
    people.forEach{ println( "name = ${it.name} adult = ${(Person::isAdult)(it)}" ) }
    people.forEach{ println( "name = ${it.name} adult = ${predicate(it)}" ) }

}