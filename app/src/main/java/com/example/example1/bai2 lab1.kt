import kotlin.math.PI
import kotlin.math.sqrt
import kotlin.math.floor

fun circleArea(radius: Double): Double {
    return PI * radius * radius
}

fun squareArea(side: Double): Double {
    return side * side
}

fun triangleArea(base: Double, height: Double): Double {
    return base * height / 2
}

fun entreeOps() {
    val noodles = Noodles()
    val vegetables = Vegetables("Cabbage", "Carrot", "Onion")
    val order1 = Order(1)
    order1.addItem(noodles)
    order1.addItem(vegetables)
    order1.print()
}

fun loopOps() {
    for (i in 1..3) {
        println("Loop $i")
    }
}

fun stringOps() {
    val name = "Kotlin"
    println("Hello, $name")
}

fun mathOps() {
    val x = 16
    println("Square root of $x is ${sqrt(x.toDouble())}")
}

open class Dwelling(private var residents: Int) {
    open fun floorArea(): Double {
        return 0.0
    }
}

class RoundHut(residents: Int) : Dwelling(residents) {
    override fun floorArea(): Double {
        return PI * 3 * 3
    }
}

class SquareCabin(residents: Int) : Dwelling(residents) {
    override fun floorArea(): Double {
        return 4 * 4
    }
}

fun main() {
    println(circleArea(5.0))
    entreeOps()
    loopOps()
    stringOps()
    mathOps()

    val hut = RoundHut(3)
    val cabin = SquareCabin(2)
    println(hut.floorArea())
    println(cabin.floorArea())
}
