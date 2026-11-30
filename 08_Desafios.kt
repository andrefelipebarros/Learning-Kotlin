package aula08

// Desafios para resolver sozinho. Troque cada TODO() pela sua solucao
// e rode o main: ele diz quais testes passaram

// 1. Devolve true se a palavra for um palindromo (ignorando maiusculas)

fun ehPalindromo(palavra: String): Boolean {
    val limpa = palavra.lowercase()
    return limpa == limpa.reversed()
}

// 2. Conta quantas vogais existem no texto.

fun contaVogais(texto: String): Int {
    val vogais = setOf('a', 'e', 'i', 'o', 'u')
    return texto.lowercase().count { it in vogais }
}

// 3. Devolve o n-esimo numero de Fibonacci (fib(0)=0, fib(1)=1)

fun fibonacci(n: Int): Long {
    require(n >= 0) { "n deve ser maior ou igual a 0: $n" }
    if (n == 0) return 0L
    if (n == 1) return 1L

    var anterior = 0L
    var atual = 1L
    for (i in 2..n) {
        val proximo = anterior + atual
        anterior = atual
        atual = proximo
    }
    return atual
}

// 4. Devolve os numeros da lista sem repeticao, ordenados do maior para o menor

fun limpaEOrdena(lista: List<Int>): List<Int> =
    lista.distinct().sortedDescending()

// 5. Devolve a palavra mais longa da frase (ou null se a frase for vazia)

fun palavraMaisLonga(frase: String): String? =
    frase
        .trim()
        .takeIf { it.isNotEmpty() }
        ?.split(Regex("\\s+"))
        ?.maxByOrNull { it.length }

fun teste(nome: String, bloco: () -> Boolean) {
    val ok = try {
        bloco()
    } catch (e: NotImplementedError) {
        println("[ -- ] $nome (ainda nao implementado)")
        return
    }
    println(if (ok) "[ OK ] $nome" else "[FALHOU] $nome")
}

fun main() {
  
    teste("palindromo") { ehPalindromo("Arara") && !ehPalindromo("Kotlin") }
    teste("vogais") { contaVogais("Kotlin e legal") == 5 }
    teste("fibonacci") { fibonacci(10) == 55L && fibonacci(0) == 0L }
    teste("limpaEOrdena") { limpaEOrdena(listOf(3, 1, 3, 2, 1)) == listOf(3, 2, 1) }
    teste("palavraMaisLonga") {
        palavraMaisLonga("eu gosto de programar") == "programar" && palavraMaisLonga("") == null
    }
    
}
