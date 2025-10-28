package com.tests.locadora.service;

import com.tests.locadora.entity.CarroEntity;
import com.tests.locadora.exceptions.EntityNotFoundException;
import com.tests.locadora.repository.CarroRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CarroService {

    private final CarroRepository repository;

    public CarroService(CarroRepository repository) {
        this.repository = repository;
    }

    public CarroEntity buscarPorId(Long id )
    {
        return repository.findById( id ).orElseThrow( () -> new EntityNotFoundException( "Carro não encontrado" ) );
    }

    public CarroEntity salvar(CarroEntity carro )
    {
        if( carro.getValorDiaria() <= 0 )
            throw new IllegalArgumentException( "Preço da diária não pode ser negativa" );

        return repository.save( carro );
    }

    public List<CarroEntity> listar(){
        return repository.findAll();
    }

    public void deletar( Long id ){
        CarroEntity carroExistente = repository.findById(id)
                .orElseThrow( () -> new EntityNotFoundException( "Carro não encontrado" ) );

        repository.delete( carroExistente );
    }

    public CarroEntity atualizar( Long id, CarroEntity carroAtualizado )
    {
        CarroEntity carroExistente = repository.findById( id )
                .orElseThrow( () -> new EntityNotFoundException( "Carro não encontrado" ) );

        carroExistente.setAno( carroAtualizado.getAno() );
        carroExistente.setModelo( carroAtualizado.getModelo() );
        carroExistente.setValorDiaria( carroAtualizado.getValorDiaria() );

        return repository.save( carroExistente );
    }
}
