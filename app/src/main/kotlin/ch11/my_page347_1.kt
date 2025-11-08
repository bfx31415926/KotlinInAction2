package ch11
fun addAnswer(list: MutableList<Any>) {
    list.add(42)
}

fun main(){
    val lst: MutableList<Any> = mutableListOf<Any>("abc")
    addAnswer(lst)
    println("lst = $lst")
}