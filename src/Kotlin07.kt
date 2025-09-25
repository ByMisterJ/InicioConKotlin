open class Phone(var isScreenLightOn: Boolean = false){
    open fun switchOn() {
        isScreenLightOn = true
    }

    fun switchOff() {
        isScreenLightOn = false
    }

    fun checkPhoneScreenLight() {
        val phoneScreenLight = if (isScreenLightOn) "on" else "off"
        println("The phone screen's light is $phoneScreenLight.")
    }
}


class FoldablePhone(
    var isFolded: Boolean = false,
    isScreenLightOn: Boolean = false
) : Phone(isScreenLightOn) {

    override fun switchOn() {
        if (!isFolded) {
            isScreenLightOn = true
        } else {
            println("No se puede encender la pantalla mientras el teléfono está plegado.")
        }
    }

    fun fold() {
        isFolded = true
        println("El teléfono está ahora plegado.")
    }

    fun unfold() {
        isFolded = false
        println("El teléfono está ahora desplegado.")
    }
}

