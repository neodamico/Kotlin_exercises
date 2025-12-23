package micro_lab3

fun somarPositivos (vararg valores: Int): Int{
 return valores.filter { it > 0 }.sum()
}

fun main(){
    println(somarPositivos(2,-2,3,-3,5))
}