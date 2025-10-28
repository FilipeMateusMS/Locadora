package com.tests.locadora.model;

import com.tests.locadora.exceptions.ReservaInvalidaException;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ReservaTest {

    Cliente cliente;
    Carro carro;

    @BeforeEach
    void setUp()
    {
        cliente = new Cliente( "José" );
        carro = new Carro( "HB20", 50.00 );
    }

    @Test
    @DisplayName( "Deve criar uma reserva com sucesso")
    void deveCriarUmaReserva(){

        // execução
        Reserva reserva = new Reserva( carro, cliente, 4 );

        // verificação
        Assertions.assertThat( reserva ).isNotNull();
    }

    @Test
    void deveGerarErroAoCriarUmaReservaComDiasNegativos(){

        // JUnit
        assertThrows(ReservaInvalidaException.class, () -> new Reserva(carro, cliente, 0) );
        assertDoesNotThrow(() -> new Reserva(carro, cliente, 1) );

        //AssertJ
        var erro = Assertions.catchThrowable(() -> new Reserva(carro, cliente, 0) );

        Assertions.assertThat(erro)
                .isInstanceOf(ReservaInvalidaException.class)
                .hasMessage( "Quantidade de dias da reserva deve ser no mínimo 1" );
    }


    @Test
    @DisplayName( "Validar o total do aluguel")
    void deveCalcularOTotalDoAluguel()
    {
        Reserva reserva = new Reserva( carro, cliente, 10 );

        double total = reserva.calcularPrecoReserva();

        Assertions.assertThat( total ).isEqualTo( 450.00 );
    }
}
