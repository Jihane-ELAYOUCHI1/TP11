package TP11
//1
fun divide(dividend: Int, divisor: Int): Int? {
//2
    return try {
        dividend / divisor
        //3 message d'erreur
    } catch (e: ArithmeticException) {
        println("Erreur : division par zéro impossible.")
        null
    }
}
// 4
fun main() {
    val result1 = divide(10, 2)
    println("Résultat de 10 / 2 = $result1")

    val result2 = divide(10, 0)
    println("Résultat de 10 / 0 = $result2")
}

