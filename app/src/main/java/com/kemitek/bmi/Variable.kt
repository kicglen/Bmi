package com.kemitek.bmi

import androidx.annotation.Nullable

fun main() {
    val array = intArrayOf(2,5,8)
    val ss = arrayOf("SUN","MON","TUE")
    println(ss.get(0))
    //For
    val range = 0..10
    for (i in 0..array.size-1) {
        print(array[i])
    }
    println()

    var name:String? = "Hank"
    println(name?.length)
    println(name ?: 0)

    var counter = 0;
    counter = counter + 1
    counter++
    counter = counter - 1
    println(counter)
    println(10 / 3.0)
    //Boolean
    var b = false;
    var a = true;
    println(a && b)  //and
    println(a || b)  //or
    //
    val num = -8
    println(num <= 5 && num >= -3)
    println(num > 5 || num < -3)
}