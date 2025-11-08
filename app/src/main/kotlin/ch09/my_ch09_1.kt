package ch09.ex3_4_ImplementingYourOwnDelegatedProperties3

import ch09.ImplementingDelegatedProperties.Observable
import ch09.ImplementingDelegatedProperties.Observer
import kotlin.properties.Delegates
import kotlin.reflect.KProperty

class Person(val name: String, age: Int, salary: Int) : Observable() {
    private val onChange = {
            property: KProperty<*>, oldValue: Any?,
            newValue: Any?,
        ->
        notifyObservers(property.name, oldValue, newValue)
    }

    var age by Delegates.observable(age, onChange)
    var salary by Delegates.observable(salary, onChange)
}

fun main() {
    val p = Person("Seb", 28, 1000)
    p.observers += Observer { propName, oldValue, newValue ->
        println(
            """
            Property $propName changed from $oldValue to $newValue!
            """.trimIndent()
        )
    }
    p.age = 29
    // Property age changed from 28 to 29!
    p.salary = 1500
// Property salary changed from 1000 to 1500!
}