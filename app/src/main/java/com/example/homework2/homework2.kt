package com.example.homework2

import java.sql.Types
import kotlin.random.Random

fun main() {

    var answer: String = ""

    do{
        print("To start program click \"Enter\" ")
        readLine()

        println("Please input text which also contains numbers")

        var strX: String = readLine()!!

        println("Please fill another value and input text which also contains numbers")
        var strY = readLine()!!

        println("Pleas enter operation \"/, *, % or !\" ")
        var operation = readLine()


        val numbers = Regex("[0-9]")
        var textToCheckX = numbers.findAll(strX)
        var textToCheckY = numbers.findAll(strY)
        var randomX = Random.nextInt(-127, 129)
        var randomY = Random.nextInt(-127, 129)
        var strNumberX = ""
        var strNumberY = ""
        var numbersFromX = 0
        var numbersFromY = 0

        if(!strX.isEmpty() && !strY.isEmpty()){
            if(strX.contains(numbers)){
                for(match in textToCheckX){
                    if(match.value == "0" && match.range.first == 0){
                        continue
                    }else {
                        strNumberX += match.value
                    }
                }
                numbersFromX = strNumberX.toInt()
            }else{
                numbersFromX = randomX
            }

            if(strY.contains(numbers)){
                for(match in textToCheckY){
                    if(match.value == "0" && match.range.first == 0){
                        continue
                    }else {
                        strNumberY += match.value
                    }
                }
                numbersFromY = strNumberY.toInt()
            }else{
                numbersFromY = randomY
            }
        }else {
            println("Neither values should be empty.")
        }

        var result : Any = 0
        var operationName = ""

        when (operation) {
            "*" -> {
                result = multiple(numbersFromX, numbersFromY)
                operationName = "namravli"
            }
            "/" -> {
                result = divide(numbersFromX.toDouble(), numbersFromY.toDouble())
                operationName = "ganayofi"
            }
            "%" -> {
                result = modulus(numbersFromX, numbersFromY)
                operationName = "gayofisas migebuli nashti"
            }
            "!" -> {
                result = factorial(numbersFromX, numbersFromY)
                operationName = "factoriali"
            }
            else -> throw IllegalArgumentException("Unknown operation")
        }

        println("$numbersFromX da $numbersFromY $operationName aris $result")
        println("Do you want to restart program <Y/N>?")
        answer = readLine()?.uppercase() ?: "N"
    }while (answer == "Y")
    println("Finishd!")

}

fun multiple(a: Int, b: Int): Int = a * b

fun divide(a: Double, b: Double): Double{
    if (b == 0.0) throw IllegalArgumentException("Cannot divide by zero")
    return a / b
}

fun modulus(a: Int, b: Int): Int {
    if (b == 0) throw IllegalArgumentException("Cannot divide by zero")
    return a % b
}

fun factorial(a: Int, b: Int) : Long{
    var n = a / b
    var result: Long = 1
    if(n < 0){
        throw IllegalArgumentException("Factorial is not for negative numbers")
    }else{
        for(i in 1..n){
            result *= i
        }
    }
    return result
}
