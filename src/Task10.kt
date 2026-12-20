open class Vehicle(
    open val name: String = "Транспортное средство",
    open val speed: Int = 0
) {
    open fun start() {
        println("$name начало движение со скоростью $speed км/ч")
    }

    open fun stop() {
        println("$name остановилось")
    }
}

class Boat(
    override val name: String = "Лодка",
    override val speed: Int = 30
) : Vehicle(name, speed) {
    override fun start() {
        println("$name начала движение со скоростью $speed км/ч")
    }

    override fun stop() {
        println("$name остановилась")
    }
}

class Plane(
    override val name: String = "Самолет",
    override val speed: Int = 800
) : Vehicle(name, speed) {
    override fun start() {
        println("$name начал движение со скоростью $speed км/ч")
    }

    override fun stop() {
        println("$name остановился")
    }
}

class Tank(
    override val name: String = "Танк",
    override val speed: Int = 40
) : Vehicle(name, speed) {
    override fun start() {
        println("$name начал движение со скоростью $speed км/ч")
    }

    override fun stop() {
        println("$name остановился")
    }
}

fun main() {
    val vehicles: List<Vehicle> = listOf(
        Vehicle(),
        Boat(),
        Plane(),
        Tank()
    )

    for (v in vehicles) {
        v.start()
        v.stop()
        println()
    }
}