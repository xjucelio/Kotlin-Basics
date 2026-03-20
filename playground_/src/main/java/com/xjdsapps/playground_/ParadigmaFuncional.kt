package com.xjdsapps.playground_

fun main() {
    // Paradigma Funcional - Funções como objetos (Lambdas)
    val somar = { a: Int, b: Int -> a + b }
    println(somar(10, 5))

    val nomes = listOf("Mario", "Ana", "João")
    nomes.filter { it.startsWith("M") }
         .forEach { println(it) }
}
