import kotlinx.coroutines.*
import kotlinx.coroutines.launch
import  kotlinx.coroutines.runBlocking
suspend fun main ()
{
    try {
        val test = Test()
        val n = test.getN()
        println("Запуск $n функций")
        GlobalScope.launch {
            for (i in 1..n)
            {
                println("$i уравнение: " + test.Area())
            }
        }
        runBlocking { delay(30000) }
    }catch (e: Exception)
    {
        println("Неверный тип данных")
    }
}
