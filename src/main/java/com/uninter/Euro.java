package com.uninter;

public non-sealed class Euro extends Moeda {
    public Euro(Double valor) {
        super(valor);
    }

    @Override
    void info() {
        IO.println("Euro: " + valor);
    }

    @Override
    Double converter() {
        return valor * 6.26; // A cotação do euro no dia 24/09/2025 é de R$ 6,26
    }
}
