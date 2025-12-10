package com.robsoncaliban.primeiroprojeto.business

class CalculadorBusiness {

    fun validarValores(distancia: String, consumo: String, valorGasolina: String): Boolean{
        return distancia.isNotEmpty() && consumo.isNotEmpty() && valorGasolina.isNotEmpty()
    }

    fun calcularLitros(distancia: Double, consumo: Double): Double{
        val distanciaDouble: Double = distancia
        val consumoDouble: Double = consumo
        return distanciaDouble / consumoDouble
    }

    fun calcularCusto(litrosNescessarios: Double, valorGasolina: Double) : Double {
        val valorDouble: Double = valorGasolina
        return litrosNescessarios * valorDouble
    }

}