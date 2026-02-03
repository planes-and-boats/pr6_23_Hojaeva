fun main() {
    try {
        var num: Int
        print("Введите трехзначное число: ")
        num = readln()!!.toInt()
        when {
            ((num / 100) == (num % 10)) -> println("первая цифра и последняя равны")
            else -> println("первая и последняя цифры не равны")
        }
    }
    catch (e:NumberFormatException) {
        println("неверный формат данных")
    }
}