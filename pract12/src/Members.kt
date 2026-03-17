class Members() {
    fun getMembers(): List<Member>
    {
        println("Меню: Заполните данные трёх пользователей через enter: имя, количество репозиториев")
        val list = listOf(
            Member(readln(), readln().toInt()),
            Member(readln(), readln().toInt()),
            Member(readln(), readln().toInt())
        )
        println("Подождите...")
        Thread.sleep(2000)
        return list.sortedByDescending { it.repos }
    }
}