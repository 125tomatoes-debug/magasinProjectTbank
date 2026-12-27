class Shop {
    private var stockSwords: Int = 3
    private var stockPotions: Int = 5
    private var stockShields: Int = 2

    private val loyalDiscount: Discount = PercentageDiscount(10)

    fun showStock() {
        println("Товары в наличии:")
        println("1. ${ProductType.IRON_SWORD.displayName} - ${ProductType.IRON_SWORD.price} монет (остаток: $stockSwords)")
        println("2. ${ProductType.HEALTH_POTION.displayName} - ${ProductType.HEALTH_POTION.price} монет (остаток: $stockPotions)")
        println("3. ${ProductType.WOODEN_SHIELD.displayName} - ${ProductType.WOODEN_SHIELD.price} монет (остаток: $stockShields)")
    }



    fun checkout(customer: Customer, promoCode: String?): PurchaseStatus {
        val basket = customer.basket

        if (basket.isEmpty()) {
            return PurchaseStatus.EmptyCart
        }


        val normalizedPromo = promoCode?.trim()?.takeIf { it.isNotEmpty() }
        val promoDiscountStrategy: Discount? = when (normalizedPromo) {
            null -> null
            "HERO10" -> PercentageDiscount(10)
            "SAVE50" -> FixedDiscount(50)
            else -> return PurchaseStatus.InvalidPromoCode
        }
      if (basket.getQuantity(ProductType.IRON_SWORD) > stockSwords ||
            basket.getQuantity(ProductType.HEALTH_POTION) > stockPotions ||
            basket.getQuantity(ProductType.WOODEN_SHIELD) > stockShields
        ) {
            return PurchaseStatus.NotEnoughStock
        }

       val originalTotal = basket.getTotalCost()
        val regularDiscount = if (customer.isLoyal()) loyalDiscount.calculate(originalTotal) else 0
        val afterRegular = originalTotal - regularDiscount
        val promoDiscount = promoDiscountStrategy?.calculate(afterRegular) ?: 0
        val finalTotal = (afterRegular - promoDiscount).coerceAtLeast(0)

        if (!customer.canAfford(finalTotal)) {
            return PurchaseStatus.NotEnoughMoney
        }
        stockSwords -= basket.getQuantity(ProductType.IRON_SWORD)
        stockPotions -= basket.getQuantity(ProductType.HEALTH_POTION)
        stockShields -= basket.getQuantity(ProductType.WOODEN_SHIELD)
        val paid = customer.pay(finalTotal)
        if (!paid) {
            stockSwords += basket.getQuantity(ProductType.IRON_SWORD)
            stockPotions += basket.getQuantity(ProductType.HEALTH_POTION)
            stockShields += basket.getQuantity(ProductType.WOODEN_SHIELD)
            return PurchaseStatus.NotEnoughMoney
        }

        val remainingBalance = customer.getBalance()
        basket.clear()

        return PurchaseStatus.Success(
            originalTotal = originalTotal,
            regularDiscount = regularDiscount,
            promoDiscount = promoDiscount,
            promoCode = normalizedPromo,
            finalTotal = finalTotal,
            remainingBalance = remainingBalance
        )
    }
}
