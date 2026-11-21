package oop_160839_KappaAlbeth.Week11

fun main() {
    val homeDevices = mutableListOf<SmartDevice>()

    val livingRoomLamp = SmartDevice("Philips WiZ Living Room", "Lighting").apply {
        isOnline = true
        powerLoad = 12
    }.also {
        homeDevices.add(it)
    }
}