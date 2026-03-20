package com.xjdsapps.playground_

enum class StatusPedido {
    AGUARDANDO_PAGAMENTO,
    PROCESSANDO,
    ENVIADO,
    ENTREGUE
}

fun main() {
    val status = StatusPedido.PROCESSANDO

    if (status == StatusPedido.PROCESSANDO) {
        println("Seu pedido está sendo preparado!")
    }

    // Usando com When (exaustivo)
    when (status) {
        StatusPedido.AGUARDANDO_PAGAMENTO -> println("Pague agora!")
        StatusPedido.PROCESSANDO -> println("Preparando...")
        StatusPedido.ENVIADO -> println("A caminho!")
        StatusPedido.ENTREGUE -> println("Chegou!")
    }
}
