package micro_lab5

fun String.telefoneFormatado(): String{
    val numero = this.filter { it.isDigit() }

    return when (numero.length){
        10 -> "(${numero.substring(0,2)}) ${numero.substring(2,6)}-${numero.substring(6)}"
        11 -> "(${numero.substring(0, 2)}) ${numero.substring(2, 7)}-${numero.substring(7)}"
        else -> "Formato inválido"
    }

}

fun main(){
    val tel1 = "19981035950"
    val tel2 = "1988802313"
    val tel3 ="meia meia meia meia"
    val tel4 = "5519981035950"

    println(tel1.telefoneFormatado())
    println(tel2.telefoneFormatado())
    println(tel3.telefoneFormatado())
    println(tel4.telefoneFormatado())
}