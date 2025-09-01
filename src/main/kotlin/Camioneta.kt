class Camioneta(patente: String, peso: Double, capacidad: Double) :
    TransporteCarga(patente, peso, capacidad) {
    override fun calcularCostoEnvio(): Double = (peso * 0.5) + 50

    override fun mostrarInfo() {
        super.mostrarInfo()
        val costo = calcularCostoEnvio()
        println("Tipo: Camioneta | Costo de Envío: $$costo")
    }
}