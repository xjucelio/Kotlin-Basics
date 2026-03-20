package com.xjdsapps.playground_

// Função sem retorno (Unit)
fun exibirMensagem() {
    println("Olá, esta é uma função sem retorno!")
}

// Função com retorno
fun somar(n1: Int, n2: Int): Int {
    return n1 + n2
}

fun main() {
    exibirMensagem()
    val resultado = somar(10, 5)
    println("Resultado da soma: $resultado")
}
