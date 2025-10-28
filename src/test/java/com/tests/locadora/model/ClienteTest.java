package com.tests.locadora.model;


import static org.junit.jupiter.api.Assertions.*;
import static org.assertj.core.api.Assertions.*;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class ClienteTest {

    @Test
    @DisplayName( "Verificar se o nome foi preenchido" )
    void deveCriarComNome(){
        Cliente cliente = new Cliente( "João" );

        String nome = cliente.getNome();

        assertNotNull( nome );
        assertThat( nome ).isEqualTo( "João");
        assertTrue( nome.startsWith( "J" ) );
        assertFalse( nome.length() == 100 );
    }

    @Test
    @DisplayName( "Verificar se o nome não foi preenchido" )
    void deveCriarSemNome(){
        Cliente cliente = new Cliente( null );
        String nome = cliente.getNome();
        assertNull( nome );
    }
}
