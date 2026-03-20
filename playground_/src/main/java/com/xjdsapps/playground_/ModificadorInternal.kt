package com.xjdsapps.playground_

// internal: visível apenas dentro do mesmo módulo (ex: playground_)
internal class RecursoMódulo {
    fun acao() {
        println("Ação dentro do módulo")
    }
}

fun main() {
    val r = RecursoMódulo()
    r.acao()
}
