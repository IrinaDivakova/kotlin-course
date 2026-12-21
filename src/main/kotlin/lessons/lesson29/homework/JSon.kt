package org.example.lessons.lesson29.homework

import java.io.File
import com.google.gson.Gson
import com.google.gson.GsonBuilder


//Задание 1
//
//Создай дата класс сотрудника компании Employee, содержащий:
//
//имя
//статус трудоустройства (булево)
//дата рождения (строка)
//должность CharacterTypes
//список подчинённых с типом Employee
data class Employee(
    val name: String,
    var isEmployed: Boolean,
    val birthDate: String,
    val position: CharacterTypes,
    val subordinates: List<Employee> = emptyList()
)
enum class CharacterTypes {
    CTO,
    UX_UI,
    CRM, // Customer Relationship Manager
    FRONTEND_DEV,
    TEAM_LEAD,
    BACKEND_DEV,
    PM,
    SYSADMIN,
    QA
}
//Задание 2
//
//Создай объекты рабочей группы так, чтобы у CTO был PM и CRM, у PM было два тим-лида (на фронт и бэк) и у каждого было по группе сотрудников подходящего для его стека профиля.
val frontendTeamLead = Employee(
    name = "Sonia",
    isEmployed = true,
    birthDate = "1998-05-12",
    position = CharacterTypes.TEAM_LEAD,
    subordinates = listOf(
        Employee(
            name = "Bill",
            isEmployed = true,
            birthDate = "1995-06-21",
            position = CharacterTypes.UX_UI
        ),
        Employee(
            name = "Charlie",
            isEmployed = true,
            birthDate = "1993-11-02",
            position = CharacterTypes.FRONTEND_DEV
        ),
        Employee(
            name = "Diana",
            isEmployed = true,
            birthDate = "1996-01-17",
            position = CharacterTypes.QA
        )
    )
)
val backendTeamLead = Employee(
    name = "Liza",
    isEmployed = true,
    birthDate = "1985-09-08",
    position = CharacterTypes.TEAM_LEAD,
    subordinates = listOf(
        Employee(
            name = "Benjamin",
            isEmployed = true,
            birthDate = "1962-04-10",
            position = CharacterTypes.BACKEND_DEV
        ),
        Employee(
            name = "Marry",
            isEmployed = true,
            birthDate = "1994-07-14",
            position = CharacterTypes.BACKEND_DEV
        ),
        Employee(
            name = "Peter",
            isEmployed = true,
            birthDate = "1995-12-07",
            position = CharacterTypes.QA
        ),
        Employee(
            name = "John",
            isEmployed = true,
            birthDate = "1999-02-19",
            position = CharacterTypes.SYSADMIN
        )
    )
)
val pm = Employee(
    name = "Marvel",
    isEmployed = true,
    birthDate = "1977-05-10",
    position = CharacterTypes.PM,
    subordinates = listOf(frontendTeamLead, backendTeamLead)
)
val crm = Employee(
    name = "Sophia",
    isEmployed = true,
    birthDate = "1991-08-23",
    position = CharacterTypes.CRM
)
val cto = Employee(
    name = "Oliver",
    isEmployed = true,
    birthDate = "1985-01-01",
    position = CharacterTypes.CTO,
    subordinates = listOf(pm, crm)
)
//Задание 3
//
//Создай функцию в которой:
//
//сериализуй CTO в текст с настройкой prettyPrinting
//текст запиши в файл в корне проекта.
// Задание 3. Сериализация CTO в JSON и запись в файл
fun saveEmployee(employee: Employee) {

    // Преобразуем объект Employee в JSON
    val employeeJson = gson.toJson(employee)

    // Записываем JSON в файл в корне проекта
    File("employees.json").writeText(employeeJson)

    println("Employee successfully saved to employees.json")
}


// Задание 4. Чтение JSON из файла и десериализация
fun readEmployee(): Employee {

    // Читаем содержимое файла
    val employeeJson = File("employees.json").readText()

    // Преобразуем JSON обратно в объект Employee
    val employee = gson.fromJson(employeeJson, Employee::class.java)

    println("\nDeserialized employee:")
    println(employee)

    return employee
}


// Задание 5. Рекурсивное получение всех сотрудников
fun getAllEmployees(employee: Employee): List<Employee> {

    // Список для хранения сотрудников
    val result = mutableListOf<Employee>()

    // Добавляем текущего сотрудника без вложенного списка подчинённых
    result.add(employee.copy(subordinates = emptyList()))

    // Рекурсивно обходим всех подчинённых
    for (subordinate in employee.subordinates) {
        result.addAll(getAllEmployees(subordinate))
    }

    return result
}


// Группировка сотрудников по должностям
fun printEmployeesByPosition(employee: Employee) {

    // Получаем плоский список всех сотрудников
    val allEmployees = getAllEmployees(employee)

    // Группируем сотрудников по должности
    val groupedEmployees = allEmployees.groupBy { it.position }

    // Выводим должности и имена сотрудников
    groupedEmployees.forEach { (position, employees) ->

        println("\n$position:")

        val names = employees.joinToString(", ") { it.name }

        println(names)
    }
}


// Главная функция
fun main() {

    // Задание 2. Создаём рабочую группу
    val cto = createWorkGroup()

    // Задание 3. Сохраняем CTO и всю структуру компании в файл
    saveEmployee(cto)

    // Задание 4. Читаем файл и восстанавливаем объект Employee
    val restoredEmployee = readEmployee()

    // Задание 5. Группируем всех сотрудников по должностям
    println("\n========== EMPLOYEES BY POSITION ==========")

    printEmployeesByPosition(restoredEmployee)
}