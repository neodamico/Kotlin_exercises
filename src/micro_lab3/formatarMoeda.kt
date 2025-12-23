package micro_lab3

fun formatarMoeda (valor: Double , simbolo: String = "R$"): String {
return "$simbolo %.2f".format(valor)
}

fun main (){
        println(formatarMoeda(10.00))
}