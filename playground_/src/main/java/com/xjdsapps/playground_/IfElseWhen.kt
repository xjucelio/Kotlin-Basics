package com.xjdsapps.playground_

fun main() {
    val nota = 7
    
    // if else
    if (nota >= 7) {
        println("Aprovado")
    } else {
        println("Reprovado")
    }

    // when (equivalente ao switch)
    val opcao = 1
    when (opcao) {
        1 -> println("Início")
        2 -> println("Configurações")
        else -> println("Opção inválida")
    }
}
