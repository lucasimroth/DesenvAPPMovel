package models

import models.models.Esportivo
import models.models.Veiculo

fun main() {
    val gerente = Gerente("Ana", 8829.90, "financeiro" )
    gerente.exibirInformações()


    val animal = Animal()
    val cachorro = Cachorro()
    val gato = Gato()

    animal.som()
    cachorro.som()
    gato.som()

    //-------------------------------
    val veiculo = Veiculo()
    veiculo.mover()

    val carro = Carro()
    carro.mover()
    carro.abastecer()

    val esportivo = Esportivo.Esportivo()
    esportivo.mover()
    esportivo.abastecer()
    esportivo.turbo()    
}