package ch08

fun fail(message: String): Nothing {
    throw IllegalStateException(message)
}

class Address( val city: String? )
class Company( val address: Address?)

fun main(){
    val company = Company( null )
    val address = company.address ?: fail("No address")
    println(address.city)
}

//Если раскомментировать закоментированный код main() внизу
// и закомментировать main() выше,
// то получим аналогичную ситуацию, только с функцией error()
// стандартной библиотеки Kotlin
//fun main(){
//    val company = Company( null )
//    val address = company.address ?: error("No address")
//    println(address.city)
//}