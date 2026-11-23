package org.example.lessons.lesson22.homeworks

//Задание 11. Создай свой тип исключения в отдельном файле, наследуемый от AssertionError и принимающий текст. Выброси это исключение в main
class MyException(message: String) : AssertionError(message)  {
}

fun main() {
    fun main() {
        throw MyException("Алярм!!")
    }
}