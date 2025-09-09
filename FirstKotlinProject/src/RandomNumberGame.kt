package com.example.basics

import kotlin.random.Random

fun main() {
    val randomNumber = Random.nextInt(1, 101) // Генерация случайного числа от 1 до 100
    var attempts = 0
    var guessed = false

    println("Угадайте число от 1 до 100!")

    while (!guessed) {
        println("Введите ваше предположение:")
        val userInput = readLine()?.toIntOrNull()

        if (userInput == null) {
            println("Пожалуйста, введите корректное число.")
            continue
        }

        attempts++

        when {
            userInput < randomNumber -> {
                println("Больше! Попробуйте еще раз.")
            }
            userInput > randomNumber -> {
                println("Меньше! Попробуйте еще раз.")
            }
            else -> {
                guessed = true
                println("Поздравляю! Вы угадали число $randomNumber за $attempts попыток.")
            }
        }
    }
}