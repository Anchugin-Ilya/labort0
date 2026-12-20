import kotlin.math.sqrt

class Vector(val x: Double, val y: Double, val z: Double) {

    fun length(): Double =
        sqrt(x * x + y * y + z * z)

    infix fun dot(other: Vector): Double =
        x * other.x + y * other.y + z * other.z

    operator fun times(other: Vector): Double =
        dot(other)
}

fun dot(v1: Vector, v2: Vector): Double =
    v1.x * v2.x + v1.y * v2.y + v1.z * v2.z

fun main() {
    val v1 = Vector(1.0, 2.0, 3.0)
    val v2 = Vector(3.0, 2.0, 1.0)

    println("Длина v1: ${v1.length()}")
    println("Скалярное произведение методом: ${v1.dot(v2)}")
    println("Инфиксная запись: ${v1 dot v2}")
    println("Оператор *: ${v1 * v2}")
    println("Внешняя функция: ${dot(v1, v2)}")
}