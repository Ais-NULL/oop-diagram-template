package com.polman.oop.diagram2code

open class Person(
    val id: String,
    name: String
) {
    var name: String = name
        set(value) {
            val trimmed = value.trim()
            validateName(trimmed)
            field = trimmed
        }

    init {
        require(id.isNotBlank()) { "id cannot be blank" }
        val trimmed = name.trim()
        validateName(trimmed)
        this.name = trimmed
    }

    protected fun validateName(name: String) {
        require(name.isNotBlank()) { "name cannot be blank" }
        require(name.length in 2..100) { "name must be 2–100 characters" }
    }

    open fun showInfo(): String {
        return "ID: $id, Name: $name"
    }

    open fun calculateFee(daysLate: Int): Double {
        return daysLate * 1000.0
    }
}
