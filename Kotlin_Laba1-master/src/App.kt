
fun main() {
    println("Hello, world!")
}

fun main2() {
    println("Today is sunny!")
}

fun main3() {
    val city = "Москва"
    var temperature = 20
    temperature += 5
    println("Город: $city, Температура: $temperature")
}

const val PI = 3.1415

fun main4() {
    println(PI)
}

fun main5() {
    val count: Int = 2
    println(count)

    val longNumber: Long = 100L
    val doubleNumber: Double = 3.14
    val floatNumber: Float = 2.5f
    val booleanValue: Boolean = true
    val charValue: Char = 'A'
    val stringValue: String = "Hello Kotlin"
    val anyValue: Any = "Any type"

    println("Long: $longNumber, Double: $doubleNumber, Boolean: $booleanValue")
}


fun main6() {
    val game = "Dota 2"
    val year = 2005
    val message = "$game - пользовательская карта для Warcraft III, разрабатываемая с $year года"
    println(message)
}



fun main7() {
    val name = "Denis"
    val age = 18
    println("Hello")
    println("My name is $name")
    println("My age is $age")
    val a = 10
    val b = 15
    val c = a + b + 8
    val str = c.toString()
    println(str)
    val numList = arrayOf(1, 2, 3)
    var x = 0
    while (x < 3) {
        println("Item $x is ${numList[x]}")
        x = x + 1
    }
}


fun main8() {
    val number: Double = 12.7
    val integerNumber: Int = number.toInt()
    println(integerNumber)


    val a: Int = 7
    val b: Double = 3.5
    val sum = a + b.toInt()
    val division = a / b
    println("Сумма: $sum, Деление: $division")
}


fun main9() {
    var x: Int = 65
    var isPunk = true
    var message = "Hello"
    var y = 15
    println("x: $x, isPunk: $isPunk, message: $message, y: $y")
}

fun main10() {
    print("Введите имя пользователя: ")
    val name = readln()
    println("Ваше имя - $name")


    print("Введите ваше имя: ")
    val userName = readln()
    print("Введите ваш возраст: ")
    val age = readln().toInt()
    print("Введите ваш пол: ")
    val gender = readln()
    println("Ваше имя: $userName. Ваш возраст: $age. Ваш пол: $gender")


    print("Введите ваше имя: ")
    val name2 = readln()
    print("Введите ваш возраст: ")
    val age2 = readln().toInt()
    println("Через 5 лет вам будет ${age2 + 5} лет.")
}


fun main11() {
    val unreadCount = 5
    val readCount = 100
    println("У вас ${unreadCount + readCount} сообщений.")

    val a = 10
    val b = 3
    println("Сумма: ${a + b}")
    println("Разность: ${a - b}")
    println("Произведение: ${a * b}")
    println("Частное: ${a / b}")
    println("Остаток: ${a % b}")


    print("Введите первое число: ")
    val num1 = readln().toInt()
    print("Введите второе число: ")
    val num2 = readln().toInt()
    println("$num1 + $num2 = ${num1 + num2}")
    println("$num1 - $num2 = ${num1 - num2}")
    println("$num1 * $num2 = ${num1 * num2}")
    println("$num1 / $num2 = ${num1 / num2}")
    println("$num1 % $num2 = ${num1 % num2}")
}


fun main12() {
    var count: Int = 10
    println("Начальное значение: $count")

    count = count + 1
    println("После count + 1: $count")

    count++
    println("После count++: $count")

    count--
    println("После count--: $count")
}


fun main13() {
    val a = 5
    val b = 2
    println("$a / $b = ${a / b}")
    println("$a % $b = ${a % b}")


    print("Введите общее количество секунд: ")
    val totalSeconds = readln().toInt()

    val hours = totalSeconds / 3600
    val minutes = totalSeconds % 3600 / 60
    val seconds = totalSeconds % 3600 % 60

    println("$totalSeconds секунд = $hours ч $minutes мин $seconds сек")
}


fun main14() {
    print("Введите температуру в Фаренгейтах: ")
    val fahrenheit = readln().toDouble()
    val celsius = (fahrenheit - 32) * (5.0 / 9.0)
    println("$fahrenheit°F = ${"%.2f".format(celsius)}°C")
}

fun task1() {
    val favoriteGame = "The Witcher 3"
    val favoriteNumber = 7
    val piValue = 3.14159
    val favoriteLetter = 'K'

    println("Любимая игра: $favoriteGame")
    println("Любимая цифра: $favoriteNumber")
    println("Число Пи: $piValue")
    println("Любимая буква: $favoriteLetter")
}

fun task3() {
    val pi = 3.14
    val radius = 5
    val area = pi * radius * radius
    println("Площадь круга: $area")

    val correctArea = pi * radius * radius
    println("Правильная площадь круга: $correctArea")
}

fun task4() {
    print("Введите ваше имя: ")
    val name = readln()
    print("Введите ваш год рождения: ")
    val birthYear = readln().toInt()
    val currentYear = 2025
    val age = currentYear - birthYear
    println("$name, вам $age лет")
}

fun task6() {
    print("Введите трехзначное число: ")
    val number = readln().toInt()
    val digit1 = number / 100
    val digit2 = (number % 100) / 10
    val digit3 = number % 10
    val sum = digit1 + digit2 + digit3
    println("Сумма цифр числа $number: $digit1 + $digit2 + $digit3 = $sum")
}

fun task7() {
    print("Введите разделитель: ")
    val raz = readln()
    print("Введите первую строку: ")
    val str1 = readln()
    print("Введите вторую строку: ")
    val str2 = readln()
    print("Введите третью строку: ")
    val str3 = readln()

    println("$str1$raz$str2$raz$str3")
}

fun task8() {
    print("Введите число: ")
    val number = readln().toInt()
    println(number)
    println(number + 1)
    println(number + 2)
}

fun task9() {
    print("Введите трехзначное число: ")
    val number = readln().toInt()
    val reversed = (number % 10) * 100 + ((number / 10) % 10) * 10 + (number / 100)
    println("Перевернутое число: $reversed")
}

fun task10() {
    print("Введите натуральное число: ")
    val number = readln().toInt()
    val hundreds = (number / 100) % 10
    println("Число сотен: $hundreds")
}

