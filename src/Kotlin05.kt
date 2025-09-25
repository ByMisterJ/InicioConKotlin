class Song(
    val titulo: String,
    val artista: String,
    val ano: Int,
    val reproducciones: Int
) {
    val esPopular: Boolean
        get() = reproducciones >= 1000

    fun imprimirDescripcion() {
        println("$titulo, interpretada por $artista, se lanzó en $ano.")
        println("Reproducciones: $reproducciones. Popular: ${if (esPopular) "Sí" else "No"}")
    }
}
