package models1

class Produto {
    var nome: String
    var preco: Double

    constructor(nome: String, preco: Double){
        this.nome = nome
        this.preco = preco
    }

    constructor(nome: String){
        this.nome = nome
        this.preco = 0.0
    }

    fun exibirInformações(){
        println("Nome: $nome")
        println("Preco: R$ $preco \n")
    }
}