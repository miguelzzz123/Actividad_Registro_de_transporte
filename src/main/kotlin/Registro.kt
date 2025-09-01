fun registrarTransporte(
    tipo: String,
    patente: String,
    peso: Double,
    capacidad: Double
): Result<out TransporteCarga> {
    return try {
        val transporte = when (tipo.lowercase()) {
            "camion" -> Camion(patente, peso, capacidad)
            "camioneta" -> Camioneta(patente, peso, capacidad)
            "drone" -> Drone(patente, peso, capacidad)
            else -> throw IllegalArgumentException("Tipo de transporte inválido")
        }
        Result.success(transporte)
    } catch (e: IllegalArgumentException) {
        Result.failure(Exception("Datos inválidos: ${e.message}"))
    } catch (e: Exception) {
        Result.failure(e)
    }
}