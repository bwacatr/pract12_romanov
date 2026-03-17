import kotlinx.coroutines.*
class Test {
    fun getN(): Int {
        try {
            println("Введите количество функций: ")
            var n = readln().toInt()

            if (n > 0)
            {
                return n
            }
            else
            {
                println("n должно быть больше 0")
                return 1
            }
        }
        catch (e: Exception)
        {
            println("Ошибка ввода")
            return  1
        }
    }
    fun Area(): String
    {
        try {
            println("Введите первое число:")
            var a = readln().toDouble()
            while (a <= 0)
            {
                println("Значение не может быть меньше или равно 0")
                println("Введите первое число:")
                a = readln().toDouble()
            }
            println("Введите второе число:")
            var b = readln().toDouble()
            while (b <= 0)
            {
                println("Значение не может быть меньше или равно 0")
                println("Введите второе число:")
                b = readln().toDouble()
            }


            println("Площадь какой фигуры вы хотите найти?")
            println("1 - прямоугольник, 2 - квадрат, 3 - равносторонний треугольник")
            var figure = readln().toInt()
            while (figure < 1 || figure > 3)
            {
                println("Значение не может быть меньше 1 или больше 3")

                println("Площадь чего вы хотите найти?")
                println("1 - прямоугольника, 2 - квадрата, 3 - равностороннего треугольника")
                figure = readln().toInt()
            }
            val result = when (figure)
            {
                1 -> a * b
                2 -> a * a
                3 -> (Math.sqrt(3.0)/4)*a*a
                else -> 0.0
            }
            return "S = $result\n"

        }catch (e: Exception)
        {
            return "Введите данные корректно"
        }
    }
}