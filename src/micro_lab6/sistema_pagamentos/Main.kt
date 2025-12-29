package micro_lab6.sistema_pagamentos

fun main() {
    val recebidos : List<Pagamento> = listOf(
        Pix(500.00,"email@meuemail.com"),
        CartaoCredito(1200.00,"Nelson Junior", "5555 9999 3212 1234"),
        Boleto(300.00,"12510688745", "0330058 . 0003589 . 1145687999822 . 45662102300")
    )

    for (p in recebidos){
        println("Método: ${p.metodo()}")
        p.confirmar()
        println("----------------------------")
    }

}