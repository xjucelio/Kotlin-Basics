package com.xjdsapps.playground_

// Em Kotlin, as classes são 'final' por padrão. Use 'open' para permitir herança.
open class Animal(val nome: String) {
    open fun emitirSom() {
        println("O animal faz um som")
    }
}

class Cachorro(nome: String) : Animal(nome) {
    override fun emitirSom() {
        println("$nome faz: Au Au!")
    }
}

fun main() {
    val animal = Animal("Genérico")
    animal.emitirSom()

    val dog = Cachorro("Rex")
    dog.emitirSom()
}
