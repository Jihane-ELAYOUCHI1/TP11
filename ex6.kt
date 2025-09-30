package TP11
//
class NegativeNumberException(message: String) : Exception(message)

// 1
fun convertToInt(str: String): Int? {
    return try {
        val number = str.toInt()

        // 5
        if (number < 0) {
            throw NegativeNumberException("Le nombre ne peut pas être négatif : $number")
        }
        number
    } catch (e: NumberFormatException) {
        println("Erreur : '$str' n'est pas un nombre valide.")
        null
    } catch (e: NegativeNumberException) {
        println("Erreur personnalisée : ${e.message}")
        null
    }
}

fun main() {
    val testValues = listOf("123", "-45", "abc", "0")

    for (value in testValues) {
        val result = convertToInt(value)
        println("Conversion de '$value' -> $result")
    }
}

