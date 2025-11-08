package ch10

fun processTheAnswer(f: Function1<Int, Int>) {
    println(f.invoke(42))
}

class Adder : (Int, Int) -> Int /*Function2<Int, Int, Int>*/ {
    override operator fun invoke(
        p1: Int,
        p2: Int
    ): Int {
        return p1 + p2
    }
}

fun main(){
    processTheAnswer{ number -> number * 6 } //252
    val adder = Adder()
    println(adder(7,5)) //12
}