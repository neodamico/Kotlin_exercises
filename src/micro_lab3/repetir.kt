package micro_lab3

fun repetir(texto: String, vezes: Int = 3): String= texto.repeat(vezes)

fun main(){
    print(repetir("Repetir esse texto \n",3))
}
