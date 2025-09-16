package com.example.example1

// assign once, cannot change
val age = 5
val name = "Rover"

// assign and change as needed
val roll = 6
var rolledValue: Int = 4

val num = 4

fun main() {
    println("hello world")
    println("This is the text to print!")
    // comments
    println("You are already $age!")
    println("You are already ${age * 365} days old, $name!")

    // call functions
    printHello()
    printBorder("*", 10)

    val diceValue = rollDice()
    println("You rolled a $diceValue")

    printBorder()
    printCakeBottom(5, 3)

    // if-else example
    if (num > 4) {
        println("The variable is greater than 4")
    } else if (num == 4) {
        println("The variable is equal to 4")
    } else {
        println("The variable is less than 4")
    }

    // roll dice game
    val rollResult = (1..6).random()
    val luckyNumber = 4

    when (rollResult) {
        luckyNumber -> println("You won!")
        1 -> println("So sorry! You rolled a 1. Try again!")
        2 -> println("Sadly, you rolled a 2. Try again!")
        3 -> println("Unfortunately, you rolled a 3. Try again!")
        4 -> println("No luck! You rolled a 4. Try again!")
        5 -> println("Don't cry! You rolled a 5. Try again!")
        6 -> println("Apologies! you rolled a 6. Try again!")
    }

    println("Dice rolled: $rollResult")
}

// define the function
fun printHello() {
    println("hello kotlin")
}

fun printBorder(border: String, timesToRepeat: Int) {
    repeat(timesToRepeat) {
        print(border)
    }
    println()
}

fun rollDice(): Int {
    return (1..6).random()
}

fun printBorder() {
    repeat(23) {
        print("=")
    }
    println()
}

fun printCakeBottom(age: Int, layer: Int) {
    repeat(layer) {
        repeat(age + 2) {
            print("@")
        }
        println()
    }
}

// simple dice class
class Dice(val numSides: Int) {
    fun roll(): Int {
        return (1..numSides).random()
    }
}
