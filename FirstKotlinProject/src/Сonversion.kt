package com.example.basics

fun main() {
    println("Выберите тип конвертации:")
    println("1. Длина")
    println("2. Вес")
    println("3. Температура")

    val choice = readLine()?.toIntOrNull()

    when (choice) {
        1 -> convertLength()
        2 -> convertWeight()
        3 -> convertTemperature()
        else -> println("Неверный выбор.")
    }
}

fun convertLength() {
    println("Введите значение длины:")
    val value = readLine()?.toDoubleOrNull() ?: return
    println("Выберите единицу измерения (м, км, см, мм):")
    val unit = readLine()

    when (unit) {
        "м" -> {
            println("Результаты конвертации:")
            println("| Единица | Значение |")
            println("|---------|----------|")
            println("| км      | ${value / 1000} |")
            println("| см      | ${value * 100} |")
            println("| мм      | ${value * 1000} |")
        }
        "км" -> {
            println("Результаты конвертации:")
            println("| Единица | Значение |")
            println("|---------|----------|")
            println("| м       | ${value * 1000} |")
            println("| см      | ${value * 100000} |")
            println("| мм      | ${value * 1000000} |")
        }
        "см" -> {
            println("Результаты конвертации:")
            println("| Единица | Значение |")
            println("|---------|----------|")
            println("| м       | ${value / 100} |")
            println("| км      | ${value / 100000} |")
            println("| мм      | ${value * 10} |")
        }
        "мм" -> {
            println("Результаты конвертации:")
            println("| Единица | Значение |")
            println("|---------|----------|")
            println("| м       | ${value / 1000} |")
            println("| км      | ${value / 1000000} |")
            println("| см      | ${value / 10} |")
        }
        else -> println("Неверная единица измерения.")
    }
}

fun convertWeight() {
    println("Введите значение веса:")
    val value = readLine()?.toDoubleOrNull() ?: return
    println("Выберите единицу измерения (кг, г, т):")
    val unit = readLine()

    when (unit) {
        "кг" -> {
            println("Результаты конвертации:")
            println("| Единица | Значение |")
            println("|---------|----------|")
            println("| г       | ${value * 1000} |")
            println("| т       | ${value / 1000} |")
        }
        "г" -> {
            println("Результаты конвертации:")
            println("| Единица | Значение |")
            println("|---------|----------|")
            println("| кг      | ${value / 1000} |")
            println("| т       | ${value / 1000000} |")
        }
        "т" -> {
            println("Результаты конвертации:")
            println("| Единица | Значение |")
            println("|---------|----------|")
            println("| кг      | ${value * 1000} |")
            println("| г       | ${value * 1000000} |")
        }
        else -> println("Неверная единица измерения.")
    }
}

fun convertTemperature() {
    println("Введите значение температуры:")
    val value = readLine()?.toDoubleOrNull() ?: return
    println("Выберите единицу измерения (C, F, K):")
    val unit = readLine()

    when (unit) {
        "C" -> {
            println("Результаты конвертации:")
            println("| Единица | Значение |")
            println("|---------|----------|")
            println("| F       | ${value * 9 / 5 + 32} |")
            println("| K       | ${value + 273.15} |")
        }
        "F" -> {
            println("Результаты конвертации:")
            println("| Единица | Значение |")
            println("|---------|----------|")
            println("| C       | ${(value - 32) * 5 / 9} |")
            println("| K       | ${(value - 32) * 5 / 9 + 273.15} |")
        }
        "K" -> {
            println("Результаты конвертации:")
            println("| Единица | Значение |")
            println("|---------|----------|")
            println("| C       | ${value - 273.15} |")
            println("| F       | ${(value - 273.15) * 9 / 5 + 32} |")
        }
        else -> println("Неверная единица измерения.")
    }
}