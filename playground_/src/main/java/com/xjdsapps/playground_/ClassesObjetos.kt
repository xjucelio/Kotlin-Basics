package com.xjdsapps.playground_

class Pessoa {
    // Propriedades
    var nome: String = ""
    var idade: Int = 0

    // Métodos
    fun andar() {
        println("$nome está andando...")
    }

    fun falar(mensagem: String) {
        println("$nome diz: $mensagem")
    }
}

fun main() {
    // Objeto
    val p1 = Pessoa()
    p1.nome = "Mario"
    p1.idade = 30
    
    p1.andar()
    p1.falar("Olá, tudo bem?")
}
