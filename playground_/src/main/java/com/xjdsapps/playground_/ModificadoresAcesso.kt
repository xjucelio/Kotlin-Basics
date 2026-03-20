package com.xjdsapps.playground_

// public: visível em qualquer lugar (padrão)
// private: visível apenas dentro da classe/arquivo
// protected: visível na classe e em subclasses

open class Usuario {
    private var senha = "123" // Apenas aqui
    protected var id = 10     // Aqui e em subclasses
    var nome = "Mario"       // Público por padrão
    
    fun imprimirId() {
        println("ID: $id")
    }
}

class Administrador : Usuario() {
    fun exibirAcesso() {
        println("Acessando ID da superclasse: $id")
        // println(senha) // Erro: senha é privada em Usuario
    }
}

fun main() {
    val u = Usuario()
    println(u.nome)
    // println(u.senha) // Erro
    // println(u.id)    // Erro
    u.imprimirId()
}
