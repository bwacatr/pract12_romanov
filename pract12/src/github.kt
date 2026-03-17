import kotlinx.coroutines.*
data class Member(var name: String, var repos: Int)
fun main() = runBlocking {
    try {


        println("Генератор исполнителей")

        println("Введите имя пользователя: ")
        val userName = readln()

        println("Введите токен или пароль: ")
        val password = readln()

        println("Меню: БЛОКИРОВКА/РАЗБЛОКИРОВКА")
        val choice: String = readln()
        println("Меню: выбран вариант $choice")

        if (choice == "БЛОКИРОВКА" || choice == "блокировка") {
            println("Выбрана кнопка загрузки участников")
            val members = Members()
            val result = members.getMembers()
            println("Результаты загрузки")
            result.forEach { user ->
                println("Участник: ${user.name}. Кол-во репрозиториев: ${user.repos}")
            }

            println("Введите имя участника, которого хотите заблокировать")
            val memberName: String = readln()
            result.forEach { user ->
                run {
                    if (memberName == user.name) {
                        println("$memberName заблокирован(а)")
                    }
                }
            }
        } else if (choice == "РАЗБЛОКИРОВКА" || choice == "разблокировка") {
            println("Выбрана кнопка загрузки участников")
            val members = Members()
            val result = members.getMembers()
            println("Результаты загрузки")
            result.forEach { user ->
                println("Участник: ${user.name}. Кол-во репрозиториев: ${user.repos}")
            }

            println("Введите имя участника, которого хотите разблокировать")
            val memberName: String = readln()
            result.forEach { user ->
                run {
                    if (memberName == user.name) {
                        println("$memberName разблокирован(а)")
                    }
                }
            }

        }
    }
    catch(e: Exception)
    {
        println("Неверный тип данных")
    }

}
