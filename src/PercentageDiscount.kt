class PercentageDiscount(private val percent: Int) : Discount {
    override fun calculate(amount: Int): Int {
        return amount * percent / 100
    }
}
