package org.example.lessons.lesson31.homework

class PhoneNumberFormatter {
    fun formatPhoneNumber(phoneNumber: String): String {
//        Очищаем строку от невалидных символов через замену всех нечисловых знаков на пустую строку. Делается это через replace который принимает regex выражение "\\D".toRegex() ( \\D - это выражение, которое находит все нечисловые значения)
//        Если длина полученной числовой строки не равна 10 или 11 знакам - выкидываем исключение
//        Если в строке 11 значений, то номер должен начинаться на 8 или 7, иначе выкидываем исключение что номер невалидный. Если условие верное, то удаляем первый символ.
//        Создаём фрагменты номера с помощью substring и вставляем их в шаблон
        val phoneNumberToValidate = phoneNumber.replace ("\\D".toRegex(), "")
//        if (phoneNumberToValidate.length != 10 && phoneNumberToValidate.length !=11) {
//            throw IllegalArgumentException("Некорректная длина номера")
//        }
        if (phoneNumberToValidate.length == 11) {
            val normalizedDigits = when (phoneNumberToValidate.length) {
                11 -> {
                    if (phoneNumberToValidate[0] != '7' && phoneNumberToValidate[0] != '8') {
                        throw IllegalArgumentException("Номер из 11 цифр должен начинаться на 7 или 8")
                    }
                    phoneNumberToValidate.drop(1)
                }
                10 -> phoneNumberToValidate
                else -> throw IllegalArgumentException("Некорректная длина номера")
            }

            val code = normalizedDigits.substring(0, 3)
            val part1 = normalizedDigits.substring(3, 6)
            val part2 = normalizedDigits.substring(6, 8)
            val part3 = normalizedDigits.substring(8, 10)

            return "+7 ($code) $part1-$part2-$part3"
        } } }



