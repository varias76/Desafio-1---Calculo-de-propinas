package com.vinkarias.calculadoradepropinas



object CalculadoraUtils { // Un 'object' en Kotlin es un singleton por defecto, como una unidad con funciones estáticas.

    fun calcularPropina(montoTotal: Double, porcentajePropina: Double): Double {
        return montoTotal * (porcentajePropina / 100)
    }

    fun calcularTotalFinal(montoTotal: Double, propina: Double): Double {
        return montoTotal + propina
    }
}