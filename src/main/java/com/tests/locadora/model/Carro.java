package com.tests.locadora.model;

public class Carro {
    private String modelo;
    private double valorDiaria;

    public Carro(String modelo, double valorDiaria) {
        this.modelo = modelo;
        this.valorDiaria = valorDiaria;
    }

    public double calcularVlAluguel( int qtDias )
    {
        double desconto = 0;

        if( qtDias >= 5 ){
            desconto = 50.0;
        }

        return ( valorDiaria * qtDias ) - desconto;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public double getValorDiaria() {
        return valorDiaria;
    }

    public void setValorDiaria(double valorDiaria) {
        this.valorDiaria = valorDiaria;
    }
}
