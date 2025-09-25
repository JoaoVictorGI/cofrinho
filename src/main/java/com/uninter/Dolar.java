package com.uninter;

public non-sealed class Dolar extends Moeda {
    public Dolar(Double valor) {
        super(valor);
    }

    @Override
    void info() {
        IO.println("Dólar: " + valor);
    }

    @Override
    Double converter() {
        return valor * 5.33; // A cotação do dólar no dia 24/09/2025 é de R$ 5,33
    }
}
