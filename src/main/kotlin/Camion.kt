class Camion(patente: String, peso: Double, capacidad: Double) :
    TransporteCarga(patente, peso, capacidad) {
    override fun calcularCostoEnvio(): Double = (peso * 0.8) + (capacidad * 0.1)

    override fun mostrarInfo() {
        super.mostrarInfo()
        val costo = calcularCostoEnvio()
        println("Tipo: Camión | Costo de Envío: $$costo")
    }
}