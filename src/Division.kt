fun main() {
   val seconds = readln().toInt()
    val hour = seconds / 60 / 60
    val secondForMinute = seconds % 3600
    val minute = secondForMinute / 60
    val leftSeconds = seconds % 60
    println("$hour : $minute : $leftSeconds")
}