import kotlin.NumberFormatException

fun main()
{
    try {
        val Abonents = mutableListOf<Abonent>()
        println("Ввод данных о абонентах")
        for (i in 1..3) {
            println("\nАбонент №$i")
            println("Введите имя: ")
            val name = readln()
            print("Введите телефон: ")
            val phone = readln()
            print("Введите начальный баланс: ")
            val balance = readln().toDouble()
            val abonent = Abonent(name, phone, balance)
            Abonents.add(abonent)
            println("Абонент добавлен!")
        }
        while (true) {
            println("\nВыберите действие:")
            println("1 - Пополнить счет")
            println("2 - Позвонить")
            println("3 - Показать всех абонентов")
            println("4 - Выйти")
            print("Ваш выбор: ")
            var choice = readln().toInt()
            when (choice) {
                1 -> {
                    println("\nПополнение счета")
                    println("Доступные абоненты:")
                    for (i in Abonents.indices) {
                        print("[$i] ")
                        Abonents[i].info()
                    }
                    print("Введите номер абонента (0-${Abonents.size - 1}): ")
                    val Num = readln().toInt()

                    if (Num in 0 until Abonents.size) {
                        print("Введите сумму пополнения: ")
                        val summa = readln().toDouble()
                        Abonents[Num].popolnit(summa)
                    } else {
                        println("Неверный номер абонента!")
                    }
                }

                2 -> {
                    println("\n--- Совершение звонка ---")
                    println("Доступные абоненты:")
                    for (i in Abonents.indices) {
                        print("[$i] ")
                        Abonents[i].info()
                    }

                    print("Введите номер абонента (0-${Abonents.size - 1}): ")
                    val Num = readln().toInt()

                    if (Num in 0 until Abonents.size) {
                        print("Введите длительность звонка (минуты): ")
                        val minutes = readln().toInt()
                        print("Введите цену за минуту: ")
                        val price = readln().toDouble()
                        Abonents[Num].Calling(minutes, price)
                    } else {
                        println("Неверный номер абонента!")
                    }
                }

                3 -> {
                    println("\nВсе абоненты")
                    for (i in Abonents.indices) {
                        print("[$i] ")
                        Abonents[i].info()
                    }
                }

                4 -> {
                    println("До свидания!")
                    break
                }

                else -> println("Неверный выбор. Побробуйте снова.")
            }
        }
    }
    catch (e: NumberFormatException)
    {
        println("Неверный формат")
    }
}