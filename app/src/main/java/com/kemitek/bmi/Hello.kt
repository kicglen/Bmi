package com.kemitek.bmi

class Hello {

}
fun main() {
    val p1 = Person("jack", 65.5f, 1.7f)
    println(p1.name + " " + p1.bmi())
    val p2 = Person("Hank", 70f, 1.6f)
    println(p2.name + " " + p2.bmi())
    p1.hello()

    //Bmi
    val w = 65.5f
    val h = 1.7f
    val bmi = w / (h * h)
    println("BMI:"+bmi)

    /*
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
    */
}