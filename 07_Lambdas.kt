package aula07

// Tema: lambdas, funcoes de ordem superior e scope functions

// Funcao que recebe outra funcao como parametro
fun aplica(valor: Int, operacao: (Int) -> Int): Int = operacao(valor)

// Funcao que devolve outra funcao
fun multiplicadorDe(fator: Int): (Int) -> Int = { it * fator }

fun repete(vezes: Int, acao: (Int) -> Unit) {
    for (i in 1..vezes) acao(i)
}

fun <A, B, C> compoe(f: (A) -> B, g: (B) -> C): (A) -> C = { x -> g(f(x)) }

data class Config(var host: String = "", var porta: Int = 0)

fun main() {
    val dobro = { n: Int -> n * 2 }
    println(dobro(4))
    println(aplica(5) { it + 1 })
    println(aplica(5, dobro))

    val triplo = multiplicadorDe(3)
    println(triplo(7))

    repete(3) { println("Rodada $it") }

    // Scope functions
    val config = Config().apply { // configura e devolve o proprio objeto
        host = "localhost"
        porta = 8080
    }
    println(config)

    val tamanho = "kotlin".let { it.length } // transforma e devolve o resultado
    println(tamanho)

    config.also { println("Log: $it") } // efeito colateral, devolve o objeto

    with(config) { println("$host:$porta") }

    // Referencia de funcao
    val palavras = listOf("b", "a", "c")
    println(palavras.map(String::uppercase))

    // EXERCICIO: escreva uma funcao 'compoe(f, g)' que devolva a
    // composicao g(f(x)) e teste com dobro e triplo.
    
    val dobroDepoisTriplo = compoe(dobro, triplo) // triplo(dobro(x))
    val triploDepoisDobro = compoe(triplo, dobro) // dobro(triplo(x))

    println("compoe(dobro, triplo)(5) = ${dobroDepoisTriplo(5)}") // 30
    println("compoe(triplo, dobro)(5) = ${triploDepoisDobro(5)}") // 30 (e para x=4: 24 vs 36)
    println("compoe(dobro, triplo)(4) = ${dobroDepoisTriplo(4)}") // 24
    println("compoe(triplo, dobro)(4) = ${triploDepoisDobro(4)}") // 36
}
