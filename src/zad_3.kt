fun main() {
    try {
        var a: Double
        var b: Double
        var c: Double
        var d: Double
        do {
            print("введите длину первой стороны конверта 1: ")
            a = readln()!!.toDouble()
        } while(a < 0)
        do {
            print("введите длину второй стороны конверта 1: ")
            b = readln()!!.toDouble()
        } while(b < 0)
        do {
            print("введите длину первой стороны конверта 2: ")
            c = readln()!!.toDouble()
        } while(c < 0)
        do {
            print("введите длину второй стороны конверта 2: ")
            d = readln()!!.toDouble()
        } while(d < 0)
        when {
            (a < c && b < d) or (a < d && b < c) -> println("первый конверт можно вложить во второй")
            (c < a && d < b)  or (c < b && d < a) -> println("второй конверт можно вложить в первый")
            else -> println("нельзя вложить один конверт в другой")
        }
    }
    catch (e:NumberFormatException) {
        println("неверный формат данных")
    }
}