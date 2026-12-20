import kotlin.math.sqrt

fun sqr(n: Double): Double = n * n

fun discriminant(a: Double, b: Double, c: Double): Double =
    sqr(b) - 4 * a * c

fun rootsNumber(a: Double, b: Double, c: Double): Int {
    val d = discriminant(a, b, c)

    return when {
        d > 0.0 -> 2
        d == 0.0 -> 1
        else -> 0
    }
}

fun quadraticRoot(a: Double, b: Double, c: Double) {
    if (a == 0.0) {
        println("Это не квадратное уравнение: a = 0")
        return
    }

    val d = discriminant(a, b, c)

    when (rootsNumber(a, b, c)) {
        0 -> println("Корней нет")
        1 -> println("Один корень: x = ${-b / (2 * a)}")
        2 -> {
            val x1 = (-b + sqrt(d)) / (2 * a)
            val x2 = (-b - sqrt(d)) / (2 * a)
            println("Корни: x1 = $x1, x2 = $x2")
        }
    }
}

fun main() {
    print("Введите a, b, c через пробел: ")
    val (a, b, c) = readln().split(" ").map { it.toDouble() }

    quadraticRoot(a, b, c)
}