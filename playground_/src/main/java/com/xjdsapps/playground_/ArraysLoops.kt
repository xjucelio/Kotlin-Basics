package com.xjdsapps.playground_

fun main() {
    // Arrays
    val nomes = arrayOf("Mario", "Ana", "João")
    println(nomes[0])

    // For Loop
    for (nome in nomes) {
        println("Nome: $nome")
    }

    for (i in 1..5) {
        println("Número: $i")
    }

    // While Loop
    var contador = 0
    while (contador < 3) {
        println("Contador: $contador")
        contador++
    }
}
