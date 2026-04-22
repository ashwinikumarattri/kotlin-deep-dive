fun main() {
    val temperature = readln().toInt()
    if (temperature > 25) {
        println("The AC is ON")
    } else if (temperature < 20) {
        println("The AC is OFF")
    } else {
        println("The AC is Idle")
    }
}