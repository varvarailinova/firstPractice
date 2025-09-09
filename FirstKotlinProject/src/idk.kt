package com.example.basics

fun main() {

    var name: String = "Варвара"
    var age: Int = 47
    var city: String = "Майкоп"

    println(" Имя: $name\n Возраст: $age\n Город: $city")

    var counter: Int = 0

    fun incrementCounter() {
        counter += 1
        println("Счетчик: $counter")
    }
    incrementCounter()
    incrementCounter()
    incrementCounter()
}