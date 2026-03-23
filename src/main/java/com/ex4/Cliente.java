package com.ex4;

public class Cliente {
    private String nome;
    private double saldo, limite;

    public Cliente(String nome, double saldo, double limite) {
        this.nome = nome;
        this.saldo = saldo;
        this.limite = limite;
    }

    public void sacar(double quantia){
        if(saldo + limite >= quantia){
            saldo -= quantia;
        }
    }

    public void depositar(double quantia){
        saldo += quantia;
    }       

    public double checarSaldo(){
        return saldo + limite;
    }

    public String obterNome(){
        return nome;
    }
}
