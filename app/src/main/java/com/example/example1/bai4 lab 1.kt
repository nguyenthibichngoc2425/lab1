package com.example.example1

import kotlinx.coroutines.*

// suspend function cần return Double
suspend fun getValue(): Double {
    // long running work or calls to other suspend functions
    return 42.0
}

// object phải để ngoài hàm
object DataProviderManager {
}

// enum cũng phải để ngoài hàm
enum class Direction {
    NORTH, SOUTH, WEST, EAST
}

fun main() = runBlocking {
    GlobalScope.launch {
        val output = getValue()
    }

    suspend fun processValue() {
        val value = getValue()
        // modify the value
    }

    val job: Job = GlobalScope.launch {
        val output = getValue()
    }
    job.cancel()

    val output = getValue()

    val deferred: Deferred<Double> = async { getValue() }
    println("Output is ${deferred.await()}")

    try {
        // code that may throw an error
    } catch (exception: Exception) {
        // handle the thrown exception
    }

    val direction = Direction.NORTH
    when (direction) {
        Direction.NORTH -> { }
        Direction.SOUTH -> { }
        Direction.WEST -> { }
        Direction.EAST -> { }
    }
}
