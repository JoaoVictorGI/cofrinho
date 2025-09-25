package com.uninter;

// Sealed para conseguir utilizar pattern matching em todas as possíveis classes, assim não tendo necessidade de um default case
public sealed abstract class Moeda permits Real, Dolar, Euro {

    Double valor;

    public Moeda(Double valor) {
        this.valor = valor;
    }

    abstract void info();

    abstract Double converter();
}
