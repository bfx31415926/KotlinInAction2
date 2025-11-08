package ch10.my1.my11.my111

data class Person( val name: String)

fun main(){
    val p = Person( "Ann" )
    val s = buildString { append(p) }
    println( "s = $s" ) //s = Person(name=Ann)

    val appendPerson: StringBuilder.() -> Unit = { append(p) }
    val s1 = buildString { appendPerson() }
    println( "s1 = $s1" ) //s1 = Person(name=Ann)
}