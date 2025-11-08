package ch12.ex1_4_ReflectionAPI3

import kotlin.reflect.KMutableProperty1
import kotlin.reflect.KProperty1

class Person1(val name: String, val age: Int)
class Person2(var name: String, var age: Int)

fun main() {
    val person1 = Person1("Alice", 29)
    val memberProperty1: KProperty1<Person1, Int> = Person1::age
    println(memberProperty1.get(person1))
    // 29

    val person2 = Person2("Alice", 29)
    val memberProperty2: KMutableProperty1<Person2, Int> = Person2::age
    memberProperty2.set(person2, 30)
    println(memberProperty2.get(person2))
    // 30
}
