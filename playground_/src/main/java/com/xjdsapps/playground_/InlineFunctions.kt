package com.xjdsapps.playground_

inline fun executarAcao(acao: () -> Unit) {
    println("Antes da ação")
    acao()
    println("Depois da ação")
}

fun main() {
    executarAcao {
        println("Executando a ação principal...")
    }
}
