package TP11
fun main() {
    val nombres = List(10) { (1..20).random() }
    println("Liste initiale : $nombres")

    val pairs = nombres.filter { it % 2 == 0 }
    println("Pairs : $pairs")

    val impairs = nombres.filter { it % 2 != 0 }
    println("Impairs : $impairs")

    val sup10 = nombres.filter { it > 10 }
    println("Supérieurs à 10 : $sup10")
}
