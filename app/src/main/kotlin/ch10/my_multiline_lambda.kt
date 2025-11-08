package ch10

inline fun f(g: (List<Int>) -> List<Int>){
    val r = g(listOf(1, 2, 3, 4, 5, 6, 7, 8))
    println(" r = $r")
}

fun main() {
    val numbers = listOf(1, 2, 3, 4, 5, 6)

    // Многострочная лямбда-функция
    val processNumbers: (List<Int>) -> List<Int> = { nums ->
        val result = mutableListOf<Int>() // Создаем новый список для хранения результата
        for (num in nums) {
            if (num % 2 == 0) { // Проверяем, является ли число четным
                result.add(num * 2) // Умножаем четное число на 2 и добавляем в результат
            }
        }
        result // Возвращаем результат
    }

    val processed = processNumbers(numbers)
    println(processed) // Вывод: [4, 8, 12]

    val ret = f{ nums ->
        val result = mutableListOf<Int>() // Создаем новый список для хранения результата
        for (num in nums) {
            if (num % 2 == 0) { // Проверяем, является ли число четным
                result.add(num * 2) // Умножаем четное число на 2 и добавляем в результат
            }
        }
        if(result.size == 4)
            return //без префикса inline для функции "f" этот return компилятор бы не пропустил

        result // Возвращаем результат
    }
        println("Сюда никогда не попадем!")

}