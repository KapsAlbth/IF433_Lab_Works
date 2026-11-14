package oop_160839_KappaAlbeth.Week10

class WalletRepository<T> {
    private val items = mutableListOf<T>()

    fun add(item: T) {
        items.add(item)
    }

    fun getAll(): List<T> {
        return items.toList()
    }

    fun findByName(keyword: String): List<T> {
        return items.filter { item ->
            when (item) {
                is Coin -> item.name.contains(keyword, ignoreCase = true)
                else -> item.toString().contains(keyword, ignoreCase = true)
            }
        }
    }
}