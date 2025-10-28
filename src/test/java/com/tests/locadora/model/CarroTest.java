package com.tests.locadora.model;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

// Não precisa ser pública
class CarroTest {

    @Test
    @DisplayName( "Calcular o valor do aluguel")
    void calcularValorAluguel(){
        // Cenário do teste
        Carro carro = new Carro( "Fiat Uno 2021", 100.00 );

        // Execução do teste
        double total = carro.calcularVlAluguel( 3 );

        // Verificação do teste
        Assertions.assertEquals( 300.00, total );
    }

    @Test
    @DisplayName( "Calcular o valor do aluguel com desconto")
    void calcularValorAluguelComDesconto(){
        // Cenário do teste
        Carro carro = new Carro( "Fiat Uno 2021", 100.00 );

        // Execução do teste
        double total = carro.calcularVlAluguel( 5 );

        // Verificação do teste
        Assertions.assertEquals( 450.00, total );
    }
}
