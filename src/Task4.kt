fun isPrime(n: Int): Boolean {
    if (n < 2) return false

    var d = 2
    while (d * d <= n) {
        if (n % d == 0) return false
        d++
    }
    return true
}

fun main() {
    print("Введите количество простых чисел n: ")
    val n = readln().toInt()

    var found = 0
    var x = 2

    while (found < n) {
        if (isPrime(x)) {
            found++
            println("$found-ое число: $x")
        }
        x++
    }
}