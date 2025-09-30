package TP11
//1
fun calculate(a: Int, b: Int, operation: (Int, Int) -> Int): Int {
    return operation(a, b)
}
//2
fun main() {
    val add: (Int, Int) -> Int = { x, y -> x + y }
    println("Addition: ${calculate(5, 3, add)}")  // 8

    val subtract: (Int, Int) -> Int = { x, y -> x - y }
    println("Soustraction: ${calculate(5, 3, subtract)}")  // 2

    val multiply: (Int, Int) -> Int = { x, y -> x * y }
    println("Multiplication: ${calculate(5, 3, multiply)}")  // 15
}
