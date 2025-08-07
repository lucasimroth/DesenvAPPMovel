package models1

class Carro (var marca: String, var modelo: String, var idade: Int){

    fun exibirInformações(){
        println("Marca: $marca")
        println("Modelo: $modelo")
        println("idade: $idade\n")
    }

}