package oop_160839_KappaAlbeth.Week11

fun main() {
    val homeDevices = mutableListOf<SmartDevice>()

    val livingRoomLamp = SmartDevice("Philips WiZ Living Room", "Lighting").apply {
        isOnline = true
        powerLoad = 12
    }.also {
        homeDevices.add(it)
    }

    SmartDevice("Ezviz Outdoor", "Camera").apply {
        isOnline = true
        powerLoad = 5
    }.also {
        println("(LOG) Kamera terhubung")
        homeDevices.add(it)
    }

    val acUnit = run {
        SmartDevice("Daikin Inverter (Kabel 3x2.5)", "HVAC", false, 800)
    }
    homeDevices.add(acUnit)

    homeDevices.add(SmartDevice("Picolo's Auto Feeder", "Pet Care", true, 10))

    val searchResult = homeDevices.find { it.category == "Camera" }
    searchResult?.let {
        println(it.diagnose())
    }

    with(homeDevices) {
        println("\n=== RINGKASAN SMART HOME ===")
        println("Total perangkat terpasang: ${this.size}")
        this.forEach { device ->
            println(device.diagnose())
        }
    }

    val totalPower = homeDevices.run { sumOf { it.powerLoad } }
    println("Total konsumsi daya: $totalPower Watt")

    println("\n=== DIAGNOSTIK SELURUH PERANGKAT ===")
    homeDevices.forEach { device ->
        println(device.diagnose())
    }
}