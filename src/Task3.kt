import kotlin.random.*

fun main() {
    val a = (0..10).random()

    while (true) {
        print("Введите число от 0 до 10: ")
        val b = readln().toInt()

        when {
            b > a -> println("Много")
            b < a -> println("Мало")
            else -> {
                println("Угадал")
                break
            }
        }
    }
}