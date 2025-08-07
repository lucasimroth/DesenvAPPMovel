package models

open class Funcionario(val nome: String, val salario: Double) {
    open fun exibirInformações(){
        println("Nome: $nome")
        println("Salario: R$ $salario")
    }
}