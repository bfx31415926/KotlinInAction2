package ch09.ex5_2_AccessingDynamicAttributesByDelegatingToMaps1

class Person {
    private val _attributes = mutableMapOf<String, String>()

    fun setAttribute(attrName: String, value: String) {
        _attributes[attrName] = value
    }

    var name: String by _attributes
    var company: String by _attributes
    fun showMap(){
        for((key,value) in _attributes ){
            println("key = $key value = $value")
        }
    }


}

fun main() {
    val p = Person()
//    val data = mapOf("name" to "Seb", "company" to "JetBrains")
//    for ((attrName, value) in data)
//        p.setAttribute(attrName, value)
//    println(p.name)
    // Seb
    p.name = "Sebastian"
    p.company = "Vector"
    println(p.name)
    println(p.company)
    p.showMap()
}