package ch04.ex2_4_2_AccessingABackingFieldFromAGetterOrSetter1

class Person(var birthYear: Int) {
    var ageIn2050
        get() = 2050 - birthYear
        set(value) {
            birthYear = 2050 - value
        }
}

fun main() {
    val p = Person( 2000 )
    p.ageIn2050 = 40
    println("ageIn2050 = ${p.ageIn2050}")
}