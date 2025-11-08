package ch10.ex5_2_UsingInlinedLambdasForResourceManagementWithWithLockUseAndUseLines1

import kotlin.io.path.Path
import kotlin.io.path.useLines

fun readFirstLineFromFile(fileName: String): String {
    Path(fileName).useLines {
        return it.first()
    }
}

fun main(){
    val fileName = "f:/Literature/Soft/Kotlin/Kotlin in Action (2 Edition)/t/t.txt"
    println("first line: ${readFirstLineFromFile(fileName)}")
}