package org.example.lessons.lesson24.homework

//    Задачи на синтаксис функций высшего порядка.
//
//    1. Создай функцию, которая:
//    принимает булево значение
//    принимает функцию, принимающую строку и ничего не возвращающую
//    возвращает целое число
fun ex1(a: Boolean, action: (String) -> Unit): Int {
    action("There must be a function")
    return 5
}
//   2. Создай функцию расширения целого числа, которая:
//    принимает функцию расширения целого числа, принимающую строку и возвращающую список строк
//    возвращает список строк
fun Int.ex2(action: Int.(String) -> List<String>): List<String> {
    val message: String = "Initialization is necessary"
    return this.action(message)// вызываем action у числа `this` и даём ему строку `message`
}
//    3. Создай функцию с двумя дженериками расширяющую первый дженерик, которая:
//    принимает функцию расширяющую первый дженерик, ничего не принимает и возвращает второй дженерик
//    возвращает второй дженерик
fun <A, B> A.ex3(action3: A.() -> B): B{
    return this.action3()
}
//    4. Создай функцию, которая:
//    принимает строку
//    возвращает функцию, которая ничего не принимает и возвращает строку
fun ex4(a: String): () -> String {
    return {"Эта функция должна возвращвть функция, а приняла она вот эту строку: $a"}

}
//   5. Создай функцию расширяющую дженерик, которая:
//    ничего не принимает
//    возвращает функцию, принимающую строку и возвращающую дженерик
fun <A> A.ex5(): (String) -> A {
    return {text -> this}
}
//Задание 6.
//Скопируй набор кодов цвета и функцию окрашивания строки в переданный в неё цвет из набора.

object Colors {
    const val RESET = "\u001B[0m"
    const val RED = "\u001B[31m"
    const val GREEN = "\u001B[32m"
    const val YELLOW = "\u001B[33m"
    const val BLUE = "\u001B[34m"
    const val PURPLE = "\u001B[35m"
    const val CYAN = "\u001B[36m"
    const val WHITE = "\u001B[37m"
}

fun String.colorize(color: String): String {
    return "$color$this${Colors.RESET}"
}
//Напиши функцию colorizeWords которая печатает слова из длинного предложения разбитого по пробелу разным цветом. Правило подбора цвета для каждого слова нужно передавать в виде функции, которая принимает слово и возвращает это же слово но уже "в цвете" через функцию colorize.
//
//Функция colorizeWords должна расширять строку и эту же строку и обрабатывать.
fun String.colorizeWords(rule: (String) -> String) {
    val words = this.split(" ")
     for (word in words) {
         val colouredWord = rule(word)
         print("$colouredWord ")
     }
}
//Напиши несколько функций обработки слов:
//
//цвет слова зависит от его характеристик (для каждой характеристики отдельный цвет):
//начинается с большой буквы
//длина меньше трёх символов
//длина больше 6 символов
//длина кратна двум
//для всех прочих отдельный цвет.
fun colouredByCharacteristics(word: String): String {
    return when {
        word.first().isUpperCase() -> word.colorize(Colors.RED)
        word.length < 3 -> word.colorize(Colors.BLUE)
        word.length > 6 -> word.colorize(Colors.PURPLE)
        word.length % 2 == 0 -> word.colorize(Colors.GREEN)
        else -> word.colorize(Colors.WHITE)
}
}
//цвет слова выбирается по очереди из списка цветов для каждого слова через счётчик. Когда счётчик доходит до края списка слов - он обнуляется и начинается заново.
fun colourByList (colorList: List<String>): (String) -> String {
    var index = 0

    return { word ->
        val color = colorList[index]
        index++
        if (index == colorList.size) {
            index = 0
        }
        word.colorize(color)
    }
}
//цвет слова выбирается по очереди из списка цветов для каждого слова через счётчик. Счётчиком управляет функция, находящаяся в изменяемой переменной. Сначала это функция с инкрементом счётчика. Когда счётчик доходит до края списка цветов, нужно заменить функцию счётчика на функцию с декрементом. Когда счётчик доходит до нуля - заменить функцию счётчика на функцию с инкрементом и так далее.
//Создай переменную с длинным текстом (например из этого урока) и вызови у этой переменной функцию colorizeWords и передай в неё по очереди каждую из функций, проверь результат в консоли.

fun main() {
    val exOne = ex1(true) { string ->
        println("What will you print I wonder...  $string")
    }

    val number = 5.ex2 {
        message -> message.split(" ").take(this)
    }
    println(number)

    val forEx4 = ex4("cow")
    println(forEx4)
    val a = forEx4()
    println("this is better: $a")

    val forEx5 = 15.5.ex5()
    println("this is fun $forEx5")
    val b5 = forEx5("cat")
    println("this is the jenerik $b5")

    val text = "функции высшего порядка это очень сложно и непонятно"
    text.colorizeWords(::colouredByCharacteristics)

    val colors = listOf(Colors.RED, Colors.GREEN, Colors.BLUE)
    val text2 = "раз два три четыре пять"

    text2.colorizeWords(colourByList(colors))

}