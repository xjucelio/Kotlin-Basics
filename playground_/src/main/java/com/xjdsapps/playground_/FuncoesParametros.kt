package com.xjdsapps.playground_

fun saudar(nome: String = "Usuário", mensagem: String = "Bem-vindo") {
    println("$mensagem, $nome!")
}

fun main() {
    // Valor padrão
    saudar()
    saudar("Mario")

    // Parâmetros nomeados
    saudar(mensagem = "Olá", nome = "Ana")
}
