package ch07

fun <T> printHashCode1(t: T) {
    println(t?.hashCode())
}

fun <T: Any> printHashCode2(t: T) {
    println(t.hashCode())
}

fun main() {
    printHashCode1(null)

//    printHashCode2(null)  //закомментированная не компилится,
                            // т.к. нельзя передать значение null, поскольку ожидается «не null»
    printHashCode2(42)
}
