import models1.Pessoa
import models1.Carro
import models1.Produto

fun main(args: Array<String>) {
    val pessoa = Pessoa("Maria", 30)
    pessoa.exibirInformações()

    val carro = Carro("Bugatti", "veyron", 3)
    carro.exibirInformações()

    val produto = Produto("lucas", 699.99)
    produto.exibirInformações()

    val produto2 = Produto("mathias")
    produto2.exibirInformações()
}