package com.xjdsapps.playground_

class Calculadora {
    // Sobrecarga de métodos: mesmo nome, parâmetros diferentes
    fun somar(n1: Int, n2: Int): Int {
        return n1 + n2
    }

    fun somar(n1: Double, n2: Double): Double {
        return n1 + n2
    }

    fun somar(n1: Int, n2: Int, n3: Int): Int {
        return n1 + n2 + n3
    }
}

fun main() {
    val calc = Calculadora()
    println(calc.somar(1, 2))
    println(calc.somar(1.5, 2.5))
    println(calc.somar(1, 2, 3))
}
