package ch02

fun main() {
    var kOuter = 0
    var kInner = 0
    outer@ while ( kOuter == 0 ) {
        if( kInner == 5 ){
            kOuter = 1
            break
        }
        while ( kInner == 0 ) {
            kInner = 5
            if ( kInner == 1 )
                break@outer
            else
                continue@outer
        }
    }
    if( kOuter == 0 )
        println( "kInner == 1" )
    else //kOuter == 1
        println( "kOuter == 1" )
}
