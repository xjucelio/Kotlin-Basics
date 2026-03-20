package com.xjdsapps.playground_

class Database {
    // companion object: permite acessar membros sem instanciar a classe (similar ao static)
    companion object {
        val NOME_BANCO = "SQLITE_PRODUCAO"
        
        fun conectar() {
            println("Conectado ao banco: $NOME_BANCO")
        }
    }
}

fun main() {
    // Acesso direto pelo nome da classe
    println(Database.NOME_BANCO)
    Database.conectar()
}
