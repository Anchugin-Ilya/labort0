class ArrayStats(private val arr: IntArray) {

    fun sumPositive(): Int =
        arr.filter { it > 0 }.sum()

    fun product(): Long =
        arr.fold(1L) { acc, x -> acc * x }

    fun average(): Double =
        if (arr.isEmpty()) 0.0 else arr.average()
}

fun main() {
    val stats = ArrayStats(intArrayOf(-2, 3, 0, 5, -1, 4))

    println("Сумма положительных элементов: ${stats.sumPositive()}")
    println("Произведение элементов: ${stats.product()}")
    println("Среднее арифметическое: ${stats.average()}")
}