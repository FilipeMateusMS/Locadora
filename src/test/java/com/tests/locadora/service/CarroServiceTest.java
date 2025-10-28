package com.tests.locadora.service;

import com.tests.locadora.entity.CarroEntity;
import com.tests.locadora.exceptions.EntityNotFoundException;
import com.tests.locadora.model.Carro;
import com.tests.locadora.repository.CarroRepository;
import org.hibernate.annotations.processing.SQL;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.test.context.jdbc.Sql;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.assertj.core.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
class CarroServiceTest {

    @InjectMocks
    CarroService service;

    @Mock
    CarroRepository repository;

    @Test
    void deveSalvarUmCarro(){
        CarroEntity carro = new CarroEntity( "Sedan", 10.0, 2026 );

        // Para mocar um método
        Mockito.when( repository.save( Mockito.any() ) ).thenReturn( carro );

        CarroEntity carroSalvo = service.salvar( carro );

        assertNotNull( carroSalvo );
        assertEquals( "Sedan", carroSalvo.getModelo() );

        // Para verificar se um método foi chamado
        Mockito.verify( repository).save( Mockito.any() );
    }

    @Test
    void deveDarErroAoTentarSalvarCarroComDiariaNegativa()
    {
        // Cenário
        CarroEntity carro = new CarroEntity( "Sedan", 0, 2027 );

        // executa e gera um erro
        Throwable erro = catchThrowable( () -> service.salvar( carro ) );

        assertThat( erro ).isInstanceOf( IllegalArgumentException.class );

        // Verifica se o método save
        Mockito.verify( repository, Mockito.never() ).save( Mockito.any() );
    }

    @Test
    void deveAtualizarUmCarro()
    {
        CarroEntity carroExistente = new CarroEntity( "Caminhonete", 90.00, 2020 );
        Mockito.when( repository.findById( Mockito.any() ) ).thenReturn( Optional.of( carroExistente ) );

        // Altera o preço e o ano
        CarroEntity carroAtualizado = new CarroEntity( "Caminhonete", 120.00, 2029 );
        carroAtualizado.setId( 3L ); // Define o registro que irá ser alterado
        Mockito.when( repository.save( Mockito.any() ) ).thenReturn( carroAtualizado );

        CarroEntity resultado = service.atualizar( 3L, carroAtualizado ); // Executa o processo

        // Faz as asssertivas
        assertNotNull( resultado );
        assertEquals( "Caminhonete", resultado.getModelo() );
        assertEquals( 3L, resultado.getId() );
        Mockito.verify( repository, Mockito.times( 1 ) ).save( Mockito.any() ); // Verifica se o método foi chamado corretamente
        Mockito.verify( repository ).findById( Mockito.any() );
    }

    @Test
    void deveDarErroAoTentarAtualizarCarroInexistente()
    {
        Mockito.when( repository.findById( Mockito.any() ) ).thenReturn( Optional.empty() ); // Simula que a base não tenha nenhum registro

        CarroEntity carroAtualizado = new CarroEntity( "Caminhonete", 90.00, 2020 );
        carroAtualizado.setId( 3L );

        var erro = catchThrowable( () -> service.atualizar( 3L, carroAtualizado ) );

        // Faz as asssertivas
        assertThat( erro ).isInstanceOf(EntityNotFoundException.class);
        Mockito.verify( repository, Mockito.never() ).save( Mockito.any() ); // Verifica se o método não foi chamado
    }
}