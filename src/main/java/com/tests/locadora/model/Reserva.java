package com.tests.locadora.model;

import com.tests.locadora.exceptions.ReservaInvalidaException;

public class Reserva {
    private Carro carro;
    private Cliente cliente;
    private int dias;

    public Reserva(Carro carro, Cliente cliente, int dias) throws ReservaInvalidaException {
        if( dias < 1 )
            throw new ReservaInvalidaException( "Quantidade de dias da reserva deve ser no mínimo 1");
        this.carro = carro;
        this.cliente = cliente;
        this.dias = dias;
    }

    public double calcularPrecoReserva()
    {
        return this.carro.calcularVlAluguel( this.dias );
    }

    public int getDias() {
        return dias;
    }

    public void setDias(int dias) {
        this.dias = dias;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public Carro getCarro() {
        return carro;
    }

    public void setCarro(Carro carro) {
        this.carro = carro;
    }
}
