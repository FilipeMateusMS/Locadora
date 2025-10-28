package com.tests.locadora.repository;

import com.tests.locadora.entity.CarroEntity;
import com.tests.locadora.model.Carro;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.jdbc.Sql;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.assertj.core.api.Assertions.*;

@DataJpaTest
@ActiveProfiles( "test" )
public class CarroRepositoryTest {

    @Autowired
    CarroRepository repository;

    CarroEntity carro;

    @BeforeEach
    void setUp() {
        carro = new CarroEntity("Honda Civic", 200.8, 2027);
    }


    @Test
    void deveSalvarUmCarro(){
        var entity = new CarroEntity( "Sedan", 100.00, 2025 );

        repository.save( entity );

        assertNotNull( entity.getId() );
    }

    @Test
    @DisplayName( "Insere no banco de daodos o modelo SUV e testa o método de busca por modelo")
    @Sql( "/sql/popular-carros.sql" )
    void deveBuscarCarroPorModelo(){
        List<CarroEntity> lista = repository.findByModelo( "SUV" );

        assertEquals( 1, lista.size() );

        CarroEntity carro = lista.getFirst();

        assertEquals( "SUV", carro.getModelo() );
    }

    @Test
    @DisplayName( "Validar se está fazendo o salvamento e a busca por id corretamente ")
    void deveBuscarCarroPorId() {
        var carroSalvo = repository.save( carro );

        Optional<CarroEntity> carroEncontrado = repository.findById(carroSalvo.getId());

        assertThat(carroEncontrado).isPresent();
        assertThat(carroEncontrado.get().getModelo()).isEqualTo("Honda Civic");
    }

    @Test
    @DisplayName( "Validar se está fazendo a atualização corretamente" )
    void deveAtualizarCarro() {
        var carroSalvo = repository.save( carro ); // inseri o registro

        carroSalvo.setAno( 2028 ); // altera um dado

        var carroAtualizado = repository.save( carroSalvo ); // atualiza o registro

        assertThat( carroAtualizado.getAno() ).isEqualTo( 2028 );
    }

    @Test
    @DisplayName( "Validar se está fazendo a deleção corretamente" )
    void deveDeletarCarro() {
        var carroSalvo = repository.save( carro ); // inseri o registro

        repository.deleteById( carro.getId() );

        Optional<CarroEntity> carroEntity = repository.findById( carroSalvo.getId() );

        assertThat( carroEntity ).isEmpty();
    }
}
