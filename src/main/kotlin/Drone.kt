class Drone(patente: String, peso: Double, capacidad: Double) :
    TransporteCarga(patente, peso, capacidad) {
    override fun calcularCostoEnvio(): Double = peso * 2.0

    override fun mostrarInfo() {
        super.mostrarInfo()
        val costo = calcularCostoEnvio()
        println("Tipo: Drone | Costo de Envío: $$costo")
    }
}