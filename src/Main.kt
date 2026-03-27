fun main() {
    println("Digite a expressão:")
    val input = readLine()

    if (input == null || input.replace(" ", "").length < 9) {
        println("Digite pelo menos 9 caracteres.")
        return
    }

    try {
        val tratada = tratarExpressao(input)
        val resultado = calcular(tratada)
        println("Resultado: $resultado")
    } catch (e: Exception) {
        println("Expressão inválida!")
    }
}

fun tratarExpressao(expr: String): String {
    val exp = expr.replace(" ", "")
    var nova = ""

    for (i in exp.indices) {
        val atual = exp[i]
        nova += atual

        if (i < exp.length - 1) {
            val prox = exp[i + 1]

            // número ou ')' seguido de '(' → adiciona *
            if ((atual.isDigit() || atual == ')') && prox == '(') {
                nova += "*"
            }

            // ')' seguido de número → adiciona *
            if (atual == ')' && prox.isDigit()) {
                nova += "*"
            }
        }
    }

    return nova
}

fun calcular(expr: String): Double {
    var novaExpr = expr

    // Resolver parênteses
    while (novaExpr.contains("(")) {
        val ini = novaExpr.lastIndexOf("(")
        val fim = novaExpr.indexOf(")", ini)
        val dentro = novaExpr.substring(ini + 1, fim)

        val valor = calcular(dentro)
        novaExpr = novaExpr.replaceRange(ini, fim + 1, valor.toString())
    }

    val valores = mutableListOf<Double>()
    val operadores = mutableListOf<Char>()

    var numero = ""

    for (c in novaExpr) {
        if (c.isDigit() || c == '.') {
            numero += c
        } else if (c in listOf('+', '-', '*', '/')) {
            if (numero.isNotEmpty()) {
                valores.add(numero.toDouble())
                numero = ""
            }
            operadores.add(c)
        }
    }

    if (numero.isNotEmpty()) {
        valores.add(numero.toDouble())
    }

    // * e /
    var i = 0
    while (i < operadores.size) {
        if (operadores[i] == '*' || operadores[i] == '/') {
            val a = valores[i]
            val b = valores[i + 1]

            val resultado = if (operadores[i] == '*') a * b else a / b

            valores[i] = resultado
            valores.removeAt(i + 1)
            operadores.removeAt(i)
        } else {
            i++
        }
    }

    // + e -
    var resultado = valores[0]
    for (j in operadores.indices) {
        if (operadores[j] == '+') {
            resultado += valores[j + 1]
        } else {
            resultado -= valores[j + 1]
        }
    }

    return resultado
}