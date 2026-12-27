class Basket {
    private var swords: Int = 0
    private var potions: Int = 0
    private var shields: Int = 0

    fun addProduct(product: ProductType, amount: Int) {
        if (amount !in 1..10) {
            println("Можно добавить от 1 до 10 единиц за одну операцию.")
            return
        }
        when (product) {
            ProductType.IRON_SWORD -> {
                if (swords + amount <= 10) {
                    swords += amount
                    println("Товар добавлен в корзину.")
                } else {
                    println("Нельзя держать в корзине больше 10 единиц одного товара.")
                }
            }

            ProductType.HEALTH_POTION -> {
                if (potions + amount <= 10) {
                    potions += amount
                    println("Товар добавлен в корзину.")
                } else {
                    println("Нельзя держать в корзине больше 10 единиц одного товара.")
                }
            }

            ProductType.WOODEN_SHIELD -> {
                if (shields + amount <= 10) {
                    shields += amount
                    println("Товар добавлен в корзину.")
                } else {
                    println("Нельзя держать в корзине больше 10 единиц одного товара.")
                }
            }
        }
    }

    fun removeProduct(product: ProductType, amount: Int) {
        if (amount !in 1..10) {
            println("Можно удалить от 1 до 10 единиц за одну операцию.")
            return
        }
        when (product) {
            ProductType.IRON_SWORD -> {
                if (swords >= amount) {
                    swords -= amount
                    println("Товар удалён из корзины.")
                } else {
                    println("В корзине нет такого количества мечей. Изменений нет.")
                }
            }

            ProductType.HEALTH_POTION -> {
                if (potions >= amount) {
                    potions -= amount
                    println("Товар удалён из корзины.")
                } else {
                    println("В корзине нет такого количества зелий. Изменений нет.")
                }
            }

            ProductType.WOODEN_SHIELD -> {
                if (shields >= amount) {
                    shields -= amount
                    println("Товар удалён из корзины.")
                } else {
                    println("В корзине нет такого количества щитов. Изменений нет.")
                }
            }
        }
    }

    fun getQuantity(product: ProductType): Int {
        return when (product) {
            ProductType.IRON_SWORD -> swords
            ProductType.HEALTH_POTION -> potions
            ProductType.WOODEN_SHIELD -> shields
        }
    }

    fun getTotalCost(): Int {
        return swords * ProductType.IRON_SWORD.price +
            potions * ProductType.HEALTH_POTION.price +
            shields * ProductType.WOODEN_SHIELD.price
    }

    fun isEmpty(): Boolean {
        return swords == 0 && potions == 0 && shields == 0
    }

    fun clear() {
        swords = 0
        potions = 0
        shields = 0
    }

    fun showInfo() {
        println("=== КОРЗИНА ===")
        if (isEmpty()) {
            println("Корзина пуста.")
            return
        }
        if (swords > 0) {
            println("${ProductType.IRON_SWORD.displayName} x$swords - ${ProductType.IRON_SWORD.price * swords}")
        }
        if (potions > 0) {
            println("${ProductType.HEALTH_POTION.displayName} x$potions - ${ProductType.HEALTH_POTION.price * potions}")
        }
        if (shields > 0) {
            println("${ProductType.WOODEN_SHIELD.displayName} x$shields - ${ProductType.WOODEN_SHIELD.price * shields}")
        }
        println("Итого без скидок: ${getTotalCost()}")
    }
}
