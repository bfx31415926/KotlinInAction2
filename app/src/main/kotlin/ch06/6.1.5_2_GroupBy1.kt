package ch06.ex1_5_2_GroupBy1

fun main() {
    val list = listOf("apple", "apricot", "banana", "cantaloupe")
    val my_map = list.groupBy(String::first)
    println(my_map.javaClass)
    println(my_map)
}
