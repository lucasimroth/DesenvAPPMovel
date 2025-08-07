package models1

class Pessoa (val nome: String, val idade: Int){
    fun exibirInformações(){
        println("Nome: $nome")
        println("Idade: $idade anos\n")
    }
}