fun main() {
    val arr = intArrayOf(1, 3, 2, 5, 4, 6, 5)

    println("Цикл for:")
    for (i in 1 until arr.size - 1) {
        if (arr[i] > arr[i - 1] && arr[i] > arr[i + 1]) {
            println(arr[i])
        }
    }

    println("Цикл while:")
    var i = 1
    while (i < arr.size - 1) {
        if (arr[i] > arr[i - 1] && arr[i] > arr[i + 1]) {
            println(arr[i])
        }
        i++
    }

    println("Оператор forEach:")
    arr.forEachIndexed { index, value ->
        if (index in 1 until arr.size - 1 &&
            value > arr[index - 1] &&
            value > arr[index + 1]
        ) {
            println(value)
        }
    }
}