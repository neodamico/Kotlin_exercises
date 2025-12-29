package micro_lab7

fun analisarNotas(notas : List<Double>): Triple<Double, Double, Double>{

    val media = notas.average()
    val maior = notas.maxOrNull()?: 0.0
    val menor = notas.minOrNull()?: 0.0

    return Triple(media, maior, menor)
}

fun main(){
    val notas = listOf(8.0, 9.5, 7.0, 6.5)
    val (media, maior, menor) = analisarNotas(notas)

    println("Média: $media")
    println("Maior nota: $maior")
    println("Menor nota $menor")


}