class Customer(
    val name: String,
    val type: CustomerType
) {
    private var balance: Int = 1000
    val basket: Basket = Basket()

    fun getBalance(): Int = balance

    fun canAfford(amount: Int): Boolean = balance >= amount

    fun pay(amount: Int): Boolean {
        if (amount < 0 || amount > balance) {
            return false
        }
        balance -= amount
        return true
    }

    fun isLoyal(): Boolean = type == CustomerType.LOYAL
}
