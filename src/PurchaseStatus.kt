sealed class PurchaseStatus {
    data class Success(
        val originalTotal: Int,
        val regularDiscount: Int,
        val promoDiscount: Int,
        val promoCode: String?,
        val finalTotal: Int,
        val remainingBalance: Int
    ) : PurchaseStatus()

    data object EmptyCart : PurchaseStatus()
    data object NotEnoughStock : PurchaseStatus()
    data object NotEnoughMoney : PurchaseStatus()
    data object InvalidPromoCode : PurchaseStatus()
}
