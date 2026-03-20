package com.xjdsapps.playground_

class Processador {
    // lateinit: permite declarar uma propriedade sem inicializar no construtor.
    // Só funciona com 'var' e tipos não primitivos (não funciona com Int, Double, etc).
    lateinit var resultado: String

    fun processar() {
        resultado = "Dados processados com sucesso!"
    }

    fun exibir() {
        // Verifica se foi inicializado para evitar exceção
        if (this::resultado.isInitialized) {
            println(resultado)
        } else {
            println("O resultado ainda não foi inicializado.")
        }
    }
}

fun main() {
    val p = Processador()
    p.exibir()
    p.processar()
    p.exibir()
}
