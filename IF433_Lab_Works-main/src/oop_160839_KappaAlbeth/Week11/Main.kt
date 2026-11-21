package oop_160839_KappaAlbeth.Week11

fun main() {
    println("=== TEST EXTENSION FUNCTIONS ===")
    println("Alex".addGreeting())
    println("Hi".repeatTimes(3))

    val text: String? = null
    println("Apakah null/empty? ${text.isNullOrEmptyCustom()}")

    println("\n=== TEST RUN FUNCTION ===")
    val result = "Kotlin".run {
        println("Memproses kata: ${this}") // 'this' bisa dihilangkan (implicit)
        this.length * 2 // Gunakan 'this.length' agar tidak bentrok dengan variabel 'length' di atas
    }
    println("Hasil kalkulasi run: $result")
}