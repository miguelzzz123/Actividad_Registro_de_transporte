fun main() {
    val transportes = mutableListOf<TransporteCarga>()

    val t1 = registrarTransporte("camion", "ABC777", 5000.0, 10000.0)
    val t2 = registrarTransporte("drone", "XDN456", 50.0, 100.0)
    val t3 = registrarTransporte("camioneta", "", 200.0, 1000.0) // Error

    listOf(t1, t2, t3).forEach { result ->
        result.fold(
            onSuccess = {
                println("✅ Registro exitoso:")
                it.mostrarInfo()
                transportes.add(it)
            },
            onFailure = {
                println("❌ Error al registrar transporte: ${it.message}")
            }
        )
        println("--------------------------------------------------")
    }

    println("📋 Vehículos registrados:")
    transportes.forEach { it.mostrarInfo() }
}