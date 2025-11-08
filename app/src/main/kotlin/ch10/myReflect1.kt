package ch10

import kotlin.reflect.KFunction1

fun main() {
    val f_ref: (Int) -> Int = { k -> k + 1 }

    // Получаем тип функции
    val functionType: KFunction1<Int, Int> = f_ref as KFunction1<Int, Int>

    println("Тип f_ref: ${functionType.returnType} с параметром типа ${functionType.parameters}")
}
