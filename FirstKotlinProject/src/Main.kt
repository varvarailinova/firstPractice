package com.example.basics
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter
fun main() {

    val currentDateTime = LocalDateTime.now()
    val formatter = DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm:ss")

    println("Автор: Студент группы ИС-33")
    println("Ильинова Варвара Денисовна")
    println("Дата запуска: ${currentDateTime.format(formatter)}")
    println("Версия Kotlin: ${KotlinVersion.CURRENT}")
}