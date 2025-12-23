package micro_lab1

fun main() {
    val nome = "jose"
    val localNascimento: String? = null
    val anoNascimento: Int? = 2026

    fun calcularIdade(): Int {
        var idade = 2025 - (anoNascimento ?: return -1)
        return idade
    }

    println("$nome tem ${calcularIdade()} anos e mora em ${localNascimento ?: "cidade não informada" }")
}