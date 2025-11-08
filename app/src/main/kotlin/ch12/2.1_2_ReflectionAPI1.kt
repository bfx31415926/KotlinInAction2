package ch12.ex1_2_ReflectionAPI1

import kotlin.reflect.KFunction
import kotlin.reflect.KFunction1
import kotlin.reflect.KFunction2

fun foo(x: Int) = println(x)
fun sum(x: Int, y: Int) = x + y

fun main() {
    val kFunction1: KFunction1<Int, Unit> = ::foo
    kFunction1.call(42)
    // 42
    println("kFunction1 = $kFunction1")
    //kFunction = fun foo(kotlin.Int): kotlin.Unit
    println("kFunction1.javaClass = ${kFunction1.javaClass}")
    //kFunction.javaClass = class ch12.ex1_2_ReflectionAPI1._2_1_2_ReflectionAPI1Kt$main$kFunction$1
    kFunction1.invoke(7)
    // 7
    kFunction1(7)
    // 7

    val kFunction2: KFunction2<Int, Int, Int> = ::sum
    println(kFunction2.call(42, 43))
    //85
    println("kFunction2 = $kFunction2")
    println("kFunction2.javaClass = ${kFunction2.javaClass}")
    println(kFunction2.invoke(42, 43))
    // 85
    println(kFunction2(42, 43))
    // 85
}
