//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
fun main() {

    println("-------------------Exercício 1-----------------------------")

        val listaCursos: MutableList<String> = mutableListOf(
            "Sistemas para Dispositivos Móveis",
            "Análise e Desenvolvimento de Sistemas")
        listaCursos.add("Técnico em Informática para Internet")
        listaCursos.add("Manutenção de Aeronaves")
        listaCursos.add("Técnico em Células")
        listaCursos.add("Processos Gerenciais")

        val cursosSistemas = listaCursos.filter {curso -> curso.contains("Sistemas") }

        for ((numero, curso) in cursosSistemas.withIndex()) {
            println("$numero – $curso")
        }
    println("\n")
    println("-------------------Exercício 2-----------------------------")


        val familiaMap: MutableMap<String, String> = mutableMapOf(
            Pair("Pai", "Pedro"),
            Pair("Mãe", "Marcela"),
            Pair("Filho", "João"),
            Pair("Caçula", "Cadu"),
            Pair("Pet", "Paçoca") )

        familiaMap.forEach { (parentesco, nome) ->
            println("$parentesco: $nome")
        }

    println("\n")
    println("-------------------Exercício 3-----------------------------")


    fun soma(i: Int, j: Int) = i + j

    fun cat(i: String, j: String): String = "$i$j"

    fun foo(i: Int, j: Int, f: (Int, Int) -> Int): Int {
        return f(i, j)
    }
    fun bar(i: String, j: String, f: (String, String) -> String): String {
        return f(i, j)
    }
        println(foo(10, 20, ::soma))
        println(bar("Ped", "ro", ::cat))



    println("\n")
    println("-------------------Exercício 4-----------------------------")

    fun som(c: Int, d: Int) = c + d

    fun catt(c: String, d: String): String = "${c}${
        d}"

    fun <T> xpto(a: T, b: T, operacao: (T, T) -> T): T {
        return operacao(a, b)
    }
        println(xpto(2, 3, ::som))
        println(xpto("Jo", "ão", ::catt))

    println("\n")
    println("-------------------Exercício 5-----------------------------")



fun processaInteiro(i: Int, f: (Int) -> Int): Int {
    return f(i)
}

fun processaInteiros(i: Int, j: Int, f: (Int, Int) -> Int): Int {
    return f(i, j)
}

fun some(i: Int, j: Int): Int {
    return i + j
}
fun multiplica(i: Int, j: Int): Int {
    return i * j
}
fun raizQuadrada(numero: Int): Int {
    for (n in 1..numero) {
        if (n * n == numero)
            return n
    }
    return -1
}


    val resultSoma = processaInteiros(5, 5, ::some)
    println("Some (5 + 5): $resultSoma")

    val resultMultiplica = processaInteiros(4, 9, ::multiplica)
    println("Multiplicação (4 * 9): $resultMultiplica")

    val resultRaiz = processaInteiro(121, ::raizQuadrada)
    println("Raiz quadrada de 121: $resultRaiz")

    println() // Linha em branco para separar

    val resultSomaLambda = processaInteiros(7, 3) { a, b -> a + b }
    println("Soma com lambda: $resultSomaLambda")

    val resultMultiplicaLambda = processaInteiros(6, 6) { a, b -> a * b }
    println("Multiplicação com lambda: $resultMultiplicaLambda")

    val resultRaizLambda = processaInteiro(25) { num ->
        for (n in 1..num) {
            if (n * n == num)
                return@processaInteiro n
        }
        -1
    }
    println("Expressões lambda: $resultRaizLambda")

    val resultRaizLambda2 = processaInteiro(49) { num ->
        (1..num).firstOrNull { it * it == num } ?: -1
    }
    println("Expressões lambda: $resultRaizLambda2")
}

