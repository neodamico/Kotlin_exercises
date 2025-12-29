package micro_lab6.sistema_pagamentos

abstract class Pagamento(val valor: Double){
    abstract fun metodo (): String
    abstract fun confirmar()
}

class Pix (
    valor: Double,
    private val chavePix : String
) : Pagamento(valor){
    override fun metodo() = "PIX"
    override fun confirmar() {
        println("Pagamento de R$ $valor, efetuado via ${metodo()} chave pix pagadora: $chavePix")
    }
}

class CartaoCredito(
    valor: Double,
    private val nomeCartao:String,
    private val numeroCartao:String,
    ): Pagamento(valor){
    override fun metodo() = "Cartão de crédito"
    override fun confirmar() {
        println("Pagamento de R$ $valor, efetuado via ${metodo()} no cartão de crédito de $nomeCartao com o final ****${numeroCartao.takeLast(4)}")
    }
}

class Boleto (
    valor: Double,
    private val cpfTitularBoleto: String,
    private val codigoBoleto: String
): Pagamento(valor){
    override fun metodo() = "Boleto"
    override fun confirmar() {
        println("Pagamento de R$ $valor, efetuado via ${metodo()} emitido no CPF número $cpfTitularBoleto com a seguinte linha de código $codigoBoleto")
    }
}