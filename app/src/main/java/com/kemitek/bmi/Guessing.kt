package com.kemitek.bmi

import kotlin.random.Random

fun main() {
    //println(Random.nextInt(1, 11))
    //println((1..10).random())
    val secret = (1..10).random()
    println("secret: $secret")
    var num_begin = 1
    var num_end = 10
    var num = 0
    var cnt = 0
    while (num != secret) {
        cnt++
        if (cnt <= 5) {
            print("Please enter a number(1-10): ")
        } else {
            print("Please enter a number($num_begin-$num_end): ")
        }
        val input = readLine()
        num = input?.toIntOrNull() ?: 0
        println("The number you enterd: $num")

        if (num < secret) {
            println("Bigger")
            num_begin = num
        } else if (num > secret) {
            println("Smaller")
            num_end = num
        } else {
            if (cnt <= 2) {
                print("Excellent,")
            } else if (cnt <= 5) {
                print("Good,")
            }
            println("You got it!")
        }
    }

}