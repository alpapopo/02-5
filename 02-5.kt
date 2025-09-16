fun main() {
    println("Задача 5: Поиск целочисленного показателя y: x^y = n")
    print("Введите число n: ")
    val n = readLine()!!.toInt()
    print("Введите основание x: ")
    val x = readLine()!!.toInt()

    if (x == 0) {
        if (n == 0) {
            println("Любой y > 0 подходит (но не определено однозначно)")
        } else if (n == 1) {
            println("y = 0")
        } else {
            println("Целочисленный показатель не существует")
        }
        return
    }

    if (x == 1) {
        if (n == 1) {
            println("y = любое целое (но минимальное: 0)")
        } else {
            println("Целочисленный показатель не существует")
        }
        return
    }

    if (x == -1) {
        if (n == 1) {
            println("y = любое четное")
        } else if (n == -1) {
            println("y = любое нечетное")
        } else {
            println("Целочисленный показатель не существует")
        }
        return
    }

    var power = 1
    var exponent = 0

// Проверка для положительных x
    if (x > 1) {
        while (power < n) {
            power *= x
            exponent++
        }
        if (power == n) {
            println("y = $exponent")
        } else {
            println("Целочисленный показатель не существует")
        }
        return
    }

// Проверка для отрицательных x (x < -1)
    if (x < -1) {
        var current = 1
        var exp = 0
        while (Math.abs(current) < Math.abs(n)) {
            current *= x
            exp++
        }
        if (current == n) {
            println("y = $exp")
        } else {
            println("Целочисленный показатель не существует")
        }
        return
    }
}