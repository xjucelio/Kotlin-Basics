package com.xjdsapps.playground_

interface Removivel {
    fun remover()
}

interface Persistivel {
    fun salvar()
}

class Produto : Removivel, Persistivel {
    override fun remover() {
        println("Produto removido")
    }

    override fun salvar() {
        println("Produto salvo no banco de dados")
    }
}

fun main() {
    val p = Produto()
    p.salvar()
    p.remover()
}
