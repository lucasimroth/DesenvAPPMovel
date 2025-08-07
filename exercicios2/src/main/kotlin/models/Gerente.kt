package models

class Gerente(nome: String, salario: Double, val departamento: String): Funcionario(nome, salario) {
    override fun exibirInformações() {
        super.exibirInformações()
        println("Departamento: $departamento")
    }
}