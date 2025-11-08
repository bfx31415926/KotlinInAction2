package ch07

fun func(s: String){
    println( "s = $s" )
}

fun main(){
    var recipient: String? = "1"
    recipient?.let{ func( it )}
    //будет выведено: s = 1

    recipient = null
    recipient?.let{ func( it )}
    //ничего не будет выведено

    recipient.let{ func( it!! )}
    //будет выкинута NullPointerException

//    recipient.let{ func( it )}
    //Если раскомментировать последнюю строку, то в текущей версии компилятор выдает ошибку на строку recipient.let { func(it) }
    // а в более ранних версиях не выдавал, и это приводило к Eception во время выполнения
}
