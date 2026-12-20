fun main() {
    val arr = intArrayOf(2, 3, 4, 5)

    println("for:")
    var product = 1L
    var min = arr[0]
    var max = arr[0]

    for (x in arr) {
        product *= x
        if (x < min) min = x
        if (x > max) max = x
    }
    println("product=$product, min=$min, max=$max")

    println("while:")
    product = 1L
    min = arr[0]
    max = arr[0]
    var i = 0

    while (i < arr.size) {
        val x = arr[i]
        product *= x
        if (x < min) min = x
        if (x > max) max = x
        i++
    }
    println("product=$product, min=$min, max=$max")

    println("forEach:")
    product = 1L
    min = arr[0]
    max = arr[0]

    arr.forEach { x ->
        product *= x
        if (x < min) min = x
        if (x > max) max = x
    }
    println("product=$product, min=$min, max=$max")

    println("reduce:")
    val productReduce = arr.map { it.toLong() }.reduce { acc, x -> acc * x }
    println("product=$productReduce")

    println("min/max:")
    println("min=${arr.minOrNull()}, max=${arr.maxOrNull()}")
}