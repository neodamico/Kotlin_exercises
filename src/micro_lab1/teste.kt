package micro_lab1

fun main (){
    val nota = 10.0

    val conceito = if (nota >= 9) "A"
    else if (nota >= 7) "B"
    else if (nota >= 5) "C"
    else "D"

    println(conceito)
}