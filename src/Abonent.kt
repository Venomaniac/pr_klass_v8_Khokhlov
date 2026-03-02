class Abonent(val name: String,
    val phoneNum: String,
    var balance: Double) {
    fun popolnit (sum : Double)
    {
        if (sum > 0)
        {
            balance += sum
            println("Счет пополнен на $sum руб. Баланс: $balance руб")
        }
        else
        {
            println("Сумма пополнения должна быть больше 0!")
        }
    }
    fun Calling (Minutes: Int, pricePerMin: Double)
    {
        val Total = Minutes * pricePerMin
        if (balance >= Total)
        {
            balance -= Total
            println("Звонок успешно прошел. Списано $Total руб")
        }
        else
        {
            println("Не хватает денег. Баланс: $balance. Не хватает: $Total")
        }
    }
    fun info()
    {
        println("Имя: $name\nТелефон: $phoneNum\nБаланс: $balance руб.")
    }
}