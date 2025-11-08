package ch03.ex5_2_2_RegularExpressionsAndTriplequotedStrings1

fun parsePathRegex(path: String) {
    val regex = """(.+)/(.+)\.(.+)""".toRegex()
    val matchResult = regex.matchEntire(path)
    if (matchResult != null) {
        val (directory, filename, extension) = matchResult.destructured
        println("Dir: $directory, name: $filename, ext: $extension")
    }
}

fun main() {
    parsePathRegex("f:/Literature/Soft/Kotlin/Kotlin in Action (2 Edition)/kotlin-in-action-2e-main/src/main/kotlin/ch03/3.5.2_2_RegularExpressionsAndTriplequotedStrings1.kt")
}
