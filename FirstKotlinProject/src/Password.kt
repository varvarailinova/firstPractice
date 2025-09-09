package com.example.basics

import kotlin.random.Random

fun main() {
    println("Введите длину пароля:")
    val length = readLine()?.toIntOrNull() ?: return

    println("Выберите типы символов для пароля:")
    println("1. Буквы (верхний и нижний регистры)")
    println("2. Цифры")
    println("3. Специальные символы")

    val options = mutableListOf<Char>()

    val choice = readLine()
    when (choice) {
        "1" -> options.addAll(('a'..'z') + ('A'..'Z'))
        "2" -> options.addAll('0'..'9')
        "3" -> options.addAll("!@#$%^&*()-_=+[]{}|;:',.<>?/~".toList())
        else -> {
            println("Неверный выбор.")
            return
        }
    }

    println("Хотите добавить другие типы символов? (да/нет)")
    if (readLine()?.lowercase() == "да") {
        println("1. Буквы (верхний и нижний регистры)")
        println("2. Цифры")
        println("3. Специальные символы")
        while (true) {
            val additionalChoice = readLine()
            when (additionalChoice) {
                "1" -> options.addAll(('a'..'z') + ('A'..'Z'))
                "2" -> options.addAll('0'..'9')
                "3" -> options.addAll("!@#$%^&*()-_=+[]{}|;:',.<>?/~".toList())
                else -> break
            }
        }
    }

    val password = generatePassword(length, options)
    println("Сгенерированный пароль: $password")
    val complexity = evaluatePasswordComplexity(password)
    println("Сложность пароля: $complexity")
}

fun generatePassword(length: Int, options: List<Char>): String {
    return (1..length)
        .map { options.random() }
        .joinToString("")
}

fun evaluatePasswordComplexity(password: String): String {
    val hasLower = password.any { it.isLowerCase() }
    val hasUpper = password.any { it.isUpperCase() }
    val hasDigit = password.any { it.isDigit() }
    val hasSpecial = password.any { "!@#$%^&*()-_=+[]{}|;:',.<>?/~`".contains(it) }

    val complexityScore = listOf(hasLower, hasUpper, hasDigit, hasSpecial).count { it }

    return when (complexityScore) {
        1 -> "Слабый"
        2 -> "Умеренный"
        3 -> "Сильный"
        4 -> "Очень сильный"
        else -> "Неопределённый"
    }
}
