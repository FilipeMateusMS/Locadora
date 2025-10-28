package com.tests.locadora.controller;

import com.tests.locadora.entity.CarroEntity;
import com.tests.locadora.exceptions.EntityNotFoundException;
import com.tests.locadora.model.Carro;
import com.tests.locadora.service.CarroService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping( "/carros" )
public class CarroController {

    private final CarroService service;

    public CarroController( CarroService service ){
        this.service = service;
    }

    @PostMapping
    // Apenas para testes deveria ser um DTO
    public ResponseEntity<Object> salvar(@RequestBody CarroEntity carro ){
        try{
            var carroSalvo = service.salvar( carro );
            return ResponseEntity.status( HttpStatus.CREATED ).body( carroSalvo );
        }
        catch (IllegalStateException e ){
            return ResponseEntity
                    .status(HttpStatus.UNPROCESSABLE_ENTITY )
                    .body(e.getMessage());
        }
    }

    @GetMapping( "{id}")
    public ResponseEntity<CarroEntity> detalhesCarro( @PathVariable Long id )
    {
        try
        {
            var carroResponse = service.buscarPorId( id );
            return ResponseEntity.ok( carroResponse );
        }
        catch ( EntityNotFoundException e )
        {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping
    public ResponseEntity<List<CarroEntity>> listar() {
        return ResponseEntity.ok( service.listar() );
    }

    @PutMapping( "{id}" )
    public ResponseEntity<Void> atualizar( @PathVariable Long id, @RequestBody CarroEntity dadosAtualizados )
    {
        try
        {
            service.atualizar( id, dadosAtualizados );
            return ResponseEntity.noContent().build();
        }
        catch ( EntityNotFoundException e )
        {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping( "{id}" )
    public ResponseEntity<Void> deletar( @PathVariable Long id )
    {
        try{
            service.deletar( id );
            return ResponseEntity.noContent().build();
        }
        catch( EntityNotFoundException e ){
            return ResponseEntity.notFound().build();
        }
    }
}