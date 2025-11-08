package ch12.ex1_3_ReflectionAPI2

import kotlin.reflect.KMutableProperty0

var counter = 0

fun main() {
    val kProperty: KMutableProperty0<Int> = ::counter
    //Два способа вызвать setter свойства
    kProperty.setter.call(21)
    kProperty.setter(22)
    println(kProperty.get())
    // 22
}
