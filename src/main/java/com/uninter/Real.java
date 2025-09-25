package com.uninter;

public non-sealed class Real extends Moeda {
    public Real(Double valor) {
        super(valor);
    }

    @Override
    void info() {
        IO.println("Real: " + valor);
    }

    @Override
    Double converter() {
        return valor;
    }
}
