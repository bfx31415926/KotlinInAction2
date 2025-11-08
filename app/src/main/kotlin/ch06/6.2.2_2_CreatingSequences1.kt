//Пример пришлось модифицировать, т.к. родительские диски не считаются директориями!
package ch06.ex2_2_2_CreatingSequences1

import java.io.File

fun File.isInsideHiddenDirectory() =
    generateSequence(this) { it.parentFile }.any { it.isHidden &&
            (!it.toString().endsWith(":\\") && (!it.toString().endsWith(":"))) }

fun File.getHiddenDirectory() =
    generateSequence(this) { it.parentFile }.find { it.isHidden &&
            (!it.toString().endsWith(":\\") && (!it.toString().endsWith(":"))) }

fun main() {
    val file1 = File("f:\\Literature\\Soft\\Kotlin\\KotlinInAction2\\.git\\index")
    println(file1.isInsideHiddenDirectory()) //true
    println(file1.getHiddenDirectory()) //true

    val file2 = File("f:\\Literature\\Soft\\Kotlin\\KotlinInAction2\\.gitignore")
    println(file2.isInsideHiddenDirectory()) //false
    println(file2.getHiddenDirectory()) //true

    val file3 = File("f:\\first.exe")
    println(file3.isInsideHiddenDirectory()) //false
    println(file3.getHiddenDirectory()) //true

    val file4 = File("d:ae.png")
    println(file4.isInsideHiddenDirectory()) //false
    println(file4.getHiddenDirectory()) //false
}
