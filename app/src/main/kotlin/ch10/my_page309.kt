package my_page309

fun main(){
    var transform: ((Int) -> String)? = {k -> (k + 1).toString()}
    val k = 5
    val str1 = transform?.invoke(k)?: k.toString()
    println("str1 = $str1")//вывод: str1 = 6

    transform = null
    val str2 = transform?.invoke(k)?: k.toString()
    println("str2 = $str2")//вывод: str2 = 5

    transform = {k -> (2 * k + 1).toString()}
    println("transform(7) = ${transform(7)}")//вывод: transform(7) = 15
}