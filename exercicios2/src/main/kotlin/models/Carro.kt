package models

import models.models.Veiculo


open class Carro : Veiculo() {
    fun abastecer() {
        println("Abastecendo o carro")
    }
}