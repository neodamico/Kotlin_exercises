package micro_lab4

fun <T> medirTempo(op:()->T): Pair<T, Long>{
    val inicio = System.currentTimeMillis()
    val resultado = op()
    val tempo = System.currentTimeMillis() - inicio
    return Pair (resultado, tempo)

}

fun main (){
    val (resultado, tempo) = medirTempo { Thread.sleep(500)
        42 }
println("Resultado:$resultado")
println("Tempo: $tempo ms")
}