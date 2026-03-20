package com.xjdsapps.playground_

class Carro(var marca: String, var modelo: String) {
    // Construtor primário (declarado no cabeçalho da classe)
    
    // Construtor secundário
    constructor(marca: String) : this(marca, "Modelo não informado") {
        println("A marca é $marca")
    }

    fun exibirDetalhes() {
        println("Marca: $marca, Modelo: $modelo")
    }
}

fun main() {
    val c1 = Carro("Ford", "Ka")
    val c2 = Carro("Fiat")
    
    c1.exibirDetalhes()
    c2.exibirDetalhes()
}
