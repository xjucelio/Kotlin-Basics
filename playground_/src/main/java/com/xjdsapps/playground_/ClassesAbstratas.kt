package com.xjdsapps.playground_

// Classes abstratas não podem ser instanciadas diretamente
abstract class Forma {
    abstract fun calcularArea(): Double // Método abstrato (sem corpo)
    
    fun imprimirDescricao() { // Método concreto
        println("Esta é uma forma geométrica.")
    }
}

class Quadrado(val lado: Double) : Forma() {
    override fun calcularArea(): Double {
        return lado * lado
    }
}

class Circulo(val raio: Double) : Forma() {
    override fun calcularArea(): Double {
        return Math.PI * raio * raio
    }
}

fun main() {
    val q = Quadrado(10.0)
    println("Área do quadrado: ${q.calcularArea()}")
    q.imprimirDescricao()

    val c = Circulo(5.0)
    println("Área do círculo: ${c.calcularArea()}")
}
