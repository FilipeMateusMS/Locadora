package com.tests.locadora.controller;

import com.tests.locadora.entity.CarroEntity;
import com.tests.locadora.exceptions.EntityNotFoundException;
import com.tests.locadora.service.CarroService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExecutableInvoker;
import org.junit.jupiter.api.extension.MediaType;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.ResultActions;
import org.springframework.test.web.servlet.assertj.MockMvcTester;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.test.web.servlet.result.MockMvcResultMatchers;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest( CarroController.class )
class CarroControllerTest {

    @Autowired
    MockMvc mvc; // cliente para simular as requisições http

    @MockitoBean
    CarroService carroService;

    @Test
    void deveSalvarUmCarro() throws Exception
    {
        // Cenário
        CarroEntity carro = new CarroEntity( 1L,"Honda civic", 120.00, 2023 );
        when( carroService.salvar( Mockito.any() ) ).thenReturn( carro );
        String json = """
                {
                    "modelo" : "Honda civic",
                    "valorDiaria": 120.0,
                    "ano": 2023
                }
                """;

        // Execução
        ResultActions result = mvc.perform( MockMvcRequestBuilders
                        .post( "/carros" )
                        .contentType( String.valueOf( MediaType.APPLICATION_JSON ) )
                        .content( json )
        );

        // Verificação
        //eventFileCreated
        result
                .andExpect(status().isCreated())
                .andExpect(MockMvcResultMatchers.jsonPath("$.id").value(1L))
                .andExpect(MockMvcResultMatchers.jsonPath("$.modelo").value("Honda civic"))
                .andExpect(MockMvcResultMatchers.jsonPath("$.ano").value("2023"));
    }

    @Test
    void deveObterDetalhesCarro() throws Exception {
        when( carroService.buscarPorId( Mockito.any() ) ).thenReturn( new CarroEntity( 1L, "Honda Civic", 254.00, 2028 ) );

        mvc.perform(
                MockMvcRequestBuilders.get( "/carros/1")
        )
            .andExpect(status().isOk() )
            .andExpect(jsonPath("$.id").value( 1L))
            .andExpect(jsonPath("$.modelo").value( "Honda Civic"))
            .andExpect(jsonPath("$.valorDiaria").value( 254.00))
            .andExpect(jsonPath("$.ano").value( 2028));
    }

    @Test
    void deveRetornarNotFoundAoTentarObterDetalhesCarroInexistente() throws Exception {
        when( carroService.buscarPorId( Mockito.any() ) ).thenThrow( EntityNotFoundException.class );

        mvc.perform(
                MockMvcRequestBuilders.get( "/carros/1")
        ).andExpect( status().isNotFound() );
    }

    @Test
    void deveListarCarros() throws Exception {
        List<CarroEntity> carros = List.of( new CarroEntity( 1L, "Argo", 150.90, 2025 ),
                                            new CarroEntity( 2L, "Fiat Mobi", 100.00, 2024 ) );

        when( carroService.listar() ).thenReturn( carros );

        mvc.perform(
                MockMvcRequestBuilders.get( "/carros" )
        )
                .andExpect( status().isOk() )
                .andExpect( jsonPath( "$[0].modelo").value( "Argo" ) )
                .andExpect( jsonPath( "$[1].modelo" ).value( "Fiat Mobi" ) );
    }

    @Test
    void deveAtualizarUmCarro() throws Exception {
        when( carroService.atualizar( Mockito.any(), Mockito.any() ) )
                .thenReturn( new CarroEntity( 1L, "Celta", 100.00, 2025 ) );

        String json = """
                {
                    "modelo" : "Celta",
                    "valorDiaria": 100.0,
                    "ano": 2025
                }
                """;

        mvc.perform(
                MockMvcRequestBuilders.put( "/carros/1" )
                        .contentType( MediaType.APPLICATION_JSON.toString() )
                        .content( json )
        ).andExpect( status().isNoContent() );
    }

    @Test
    void deveRetornarNotFoundAoAtualizarCarroInexistente() throws Exception {
        when( carroService.atualizar( Mockito.any(), Mockito.any() ) )
                .thenThrow( EntityNotFoundException.class );

        String json = """
                {
                    "modelo" : "Celta",
                    "valorDiaria": 100.0,
                    "ano": 2025
                }
                """;

        mvc.perform(
                MockMvcRequestBuilders.put( "/carros/1" )
                        .contentType( MediaType.APPLICATION_JSON.toString() )
                        .content( json )
        ).andExpect( status().isNotFound() );
    }

    @Test
    void deveDeletarUmCarro() throws Exception {
        Mockito.doThrow( EntityNotFoundException.class ).when( carroService ).deletar( Mockito.any() );

        mvc.perform(
                MockMvcRequestBuilders.delete( "/carros/1" )
        ).andExpect( status().isNotFound() );
    }
}