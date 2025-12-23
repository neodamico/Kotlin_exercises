package micro_lab4

fun aplicarLista(lista: List<Int>, op:(Int) -> Int): List<Int>{
 return lista.map(op)
}

fun main () {
    val numeros = listOf(1,4,7,10,15)

    val dobrados = aplicarLista(numeros) {it*2}
    val maioresQueDez = dobrados.filter { it > 10 }

    println("Originais: $numeros")
    println("Dobrados: $dobrados")
    println("Maiores que 10: $maioresQueDez")
}