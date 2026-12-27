class FixedDiscount(private val discountAmount: Int) : Discount {
    override fun calculate(amount: Int): Int {
        return minOf(discountAmount, amount)
    }
}
