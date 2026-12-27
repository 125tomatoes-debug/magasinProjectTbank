fun readIntOrNullSafe(prompt: String? = null): Int? {
    if (prompt != null) {
        println(prompt)
    }
    return readlnOrNull()?.trim()?.toIntOrNull()
}

fun selectProduct(): ProductType? {
    println("Выберите товар:")
    println("1. ${ProductType.IRON_SWORD.displayName}")
    println("2. ${ProductType.HEALTH_POTION.displayName}")
    println("3. ${ProductType.WOODEN_SHIELD.displayName}")
    val choice = readIntOrNullSafe("Введите номер товара:")
    return when (choice) {
        1 -> ProductType.IRON_SWORD
        2 -> ProductType.HEALTH_POTION
        3 -> ProductType.WOODEN_SHIELD
        else -> {
            println("Некорректный выбор товара.")
            null
        }
    }
}

fun addToBasket(customer: Customer) {
    val product = selectProduct() ?: return
    val amount = readIntOrNullSafe("Введите количество (1-10):")
    if (amount == null) {
        println("Некорректный ввод количества.")
        return
    }
    customer.basket.addProduct(product, amount)
}

fun removeFromBasket(customer: Customer) {
    val product = selectProduct() ?: return
    val amount = readIntOrNullSafe("Введите количество (1-10):")
    if (amount == null) {
        println("Некорректный ввод количества.")
        return
    }
    customer.basket.removeProduct(product, amount)
}

fun printReceipt(result: PurchaseStatus.Success) {
    println("=== ЧЕК ===")
    println("Исходная сумма: ${result.originalTotal} монет")
    if (result.regularDiscount > 0) {
        println("Скидка постоянного покупателя (10%): -${result.regularDiscount} монет")
    } else {
        println("Скидка постоянного покупателя: 0 монет")
    }
    val promoLabel = result.promoCode ?: "не указан"
    if (result.promoDiscount > 0) {
        println("Промокод $promoLabel: -${result.promoDiscount} монет")
    } else {
        println("Промокод $promoLabel: скидка не применена")
    }
    println("Итоговая стоимость: ${result.finalTotal} монет")
    println("Остаток баланса: ${result.remainingBalance} монет")
}

fun checkout(shop: Shop, customer: Customer) {
    println("Введите промокод (или оставьте пустым):")
    val promo = readlnOrNull()
    val result = shop.checkout(customer, promo)
    when (result) {
        is PurchaseStatus.Success -> {
            println("Покупка успешно оформлена!")
            printReceipt(result)
        }
        PurchaseStatus.EmptyCart -> println("Ошибка: корзина пуста.")
        PurchaseStatus.NotEnoughStock -> println("Ошибка: на складе недостаточно товара.")
        PurchaseStatus.NotEnoughMoney -> println("Ошибка: недостаточно денег для покупки.")
        PurchaseStatus.InvalidPromoCode -> println("Ошибка: неизвестный промокод. Покупка отменена.")
    }
}

fun createCustomer(): Customer {
    println("Введите имя покупателя:")
    val nameInput = readlnOrNull()?.trim()
    val name = if (nameInput.isNullOrEmpty()) "Покупатель" else nameInput

    println("Выберите тип покупателя:")
    println("1 - Обычный")
    println("2 - Постоянный")
    val typeChoice = readIntOrNullSafe()
    val type = when (typeChoice) {
        2 -> CustomerType.LOYAL
        else -> {
            if (typeChoice != 1) {
                println("Некорректный выбор, установлен тип: Обычный.")
            }
            CustomerType.REGULAR
        }
    }
    return Customer(name, type)
}

fun main() {
    val shop = Shop()
    val customer = createCustomer()

    var exitShop = false
    while (!exitShop) {
        println("=== ADVENTURE SHOP ===")
        println("Покупатель: ${customer.name} (${customer.type.displayName})")
        println("Баланс: ${customer.getBalance()} монет")
        println("1. Посмотреть товары")
        println("2. Добавить товар в корзину")
        println("3. Удалить товар из корзины")
        println("4. Посмотреть корзину")
        println("5. Оформить покупку")
        println("6. Посмотреть баланс")
        println("0. Выход")
        println("Выберите действие:")

        val choice = readIntOrNullSafe()
        when (choice) {
            1 -> shop.showStock()
            2 -> addToBasket(customer)
            3 -> removeFromBasket(customer)
            4 -> customer.basket.showInfo()
            5 -> checkout(shop, customer)
            6 -> println("Баланс: ${customer.getBalance()} монет")
            0 -> {
                exitShop = true
            }
            null -> println("Некорректный ввод. Попробуйте снова.")
            else -> println("Некорректный пункт меню. Попробуйте снова.")
        }
    }
}
