package models.models

import models.Carro

class Esportivo {
    class Esportivo : Carro() {
        fun turbo() {
            println("Turbo ativado!")
        }
    }
}