package com.example.basics

fun main() {
    // Неизменяемые переменные (val)
    val university = "МГУ"
    val course = 2
    val subject = "Программирование"

    println("Университет: $university")
    println("Курс: $course")
    println("Предмет: $subject")

    // Изменяемые переменные (var)
    var studentCount = 25
    var averageGrade = 4.2

    println("\nНачальное количество студентов: $studentCount")
    println("Средняя оценка: $averageGrade")

    // Изменение значений
    studentCount = 28
    averageGrade = 4.3

    println("\nОбновленные данные:")
    println("Количество студентов: $studentCount")
    println("Средняя оценка: $averageGrade")

    // Демонстрация области видимости
    demonstrateScope()
}
fun demonstrateScope() {
    val localVariable = "Локальная переменная"
    println("\nВ функции demonstrateScope(): $localVariable")
}