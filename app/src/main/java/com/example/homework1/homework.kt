package com.example.homework1

fun main(){

    //Task1
    val tasks = Tasks()
    val task1 = tasks.findTowNumberGcd(12, 18)
    println("Task 1 retrun GCD of tow number")
    println("$task1 \n")

    val task2 = tasks.findTwoNumberLcm(12, 18)
    println("Task 2 retrun LCM of tow number")
    println("$task2 \n")

    //Task3
    val task3 = tasks.findSymbol("Hello this is kotilin $")
    println("Task 3 check if string contains '$' symbol")
    println("$task3 \n")

    //Task4
    val task4 = tasks.sumEvenNumbers(1)
    println("Task 4 counts even numbers up to 100")
    println("$task4 \n")

    //Task5
    val task5 = tasks.reversedNum(10220)
    println("Task 5 return reversed number")
    println("$task5 \n")

    //Task6
    val task6 = tasks.checkPalindrome("Radar")
    println("Task 6 Checks if the tecxt is  palindrome")
    println(task6)
}

class Tasks(){

    //Task1 იპოვე ორი რიცხვის უსგ
    fun findTowNumberGcd(numberOne: Int, numberTwo: Int) :Int{
        val firstNumber = maxOf(numberOne, numberTwo)
        val secondNumber = minOf(numberOne, numberTwo)
        var gcd = 1

        for(i in 1..secondNumber){
            if(secondNumber % i == 0){
                if(firstNumber % i == 0) gcd = i
            }
        }
        return  gcd
    }

    //Task2
    fun findTwoNumberLcm(numberOne: Int, numberTwo: Int) : Int{
        var gcd = findTowNumberGcd(numberOne, numberTwo)
        return numberOne * numberTwo / gcd
    }

    //Task3
    fun findSymbol(text: String) :String {
        val char = text.contains('$')

        if(char){
            return "text contains symbol '$'"
        }else{
            return "text does not contains symbol '$'"
        }
    }

    //Task4
    fun sumEvenNumbers(n: Int, sum: Int = 0) : Int {
        return if (n == 100){
            sum
        }else{
            var findEven = if(n % 2 == 0) sum + n else sum
            sumEvenNumbers(n + 1, findEven)
        }
    }

    //Task5
    fun reversedNum(number: Int): String {
        var num = number
        var reversed = ""

        while (num != 0){
            reversed += num % 10
            num /= 10
        }

        var firstChar = reversed.first()
        var corected = ""

        if (firstChar == '0'){
            corected = reversed.drop(1)
        }
        return corected
    }

    //Task6
    fun checkPalindrome(text: String) : String{
        var reversedText = ""
        for(i in text.length - 1 downTo 0){
            reversedText += text[i].lowercase()
        }

        if (text.lowercase() == reversedText){
            return "This text '$text' is palindrome"
        }else{
            return "This text '$text' is not a palindrome"
        }
    }
}