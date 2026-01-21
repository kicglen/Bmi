package com.kemitek.bmi

class Hello {

}

fun main() {
    val p = Person()
    p.hello()

    println("Hello Kotlin!")
    //Byte, Short, Int, Long
    val age: Int = 20
    val population = 9999L
    println(age.inc())
    println(population)
    val name = "Hank"
    println(name.get(1))
    //Float(320, Double(64)
    val weight:Float = 65.5f
    println(weight)
    //true, false
    val isAult = false
    //Char
    val c = 'A'

}