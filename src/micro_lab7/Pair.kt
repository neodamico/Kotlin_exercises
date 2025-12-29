package micro_lab7

fun main () {
    val nomeCompleto = "Nelson Damico".trim().split(" ").filter { it.isNotEmpty() }
    val (nome , sobrenome) = Pair(nomeCompleto.dropLast(1).joinToString(" "), nomeCompleto.last())
    println("Nome: $nome")
    println("Sobrenome: $sobrenome")

}