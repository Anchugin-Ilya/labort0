fun main() {
    var count = 0
    var sum = 0L

    while (true) {
        print("Введите число (0 — завершение): ")
        val n = readln().toInt()

        if (n == 0) break

        count++
        sum += n
    }

    val average = if (count == 0) 0.0 else sum.toDouble() / count

    println("Количество чисел: $count")
    println("Сумма: $sum")
    println("Среднее арифметическое: $average")
}