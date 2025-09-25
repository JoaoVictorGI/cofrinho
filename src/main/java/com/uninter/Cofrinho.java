package com.uninter;

import java.util.ArrayList;
import java.util.List;

public class Cofrinho {
    public ArrayList<Moeda> listaMoedas = new ArrayList<Moeda>(List.of(new Real(0.0), new Dolar(0.0), new Euro(0.0)));

    void adicionar(Moeda moeda) {
        switch (moeda) {
            case Real r -> {
                var valor = Double.parseDouble(IO.readln("Digite o valor que deseja adicionar ao cofrinho: "));
                r.valor += valor;
            }
            case Dolar d -> {
                var valor = Double.parseDouble(IO.readln("Digite o valor que deseja adicionar ao cofrinho: "));
                d.valor += valor;
            }
            case Euro e -> {
                var valor = Double.parseDouble(IO.readln("Digite o valor que deseja adicionar ao cofrinho: "));
                e.valor += valor;
            }
        }
    }

    void remover(Moeda moeda) {
        switch (moeda) {
            case Real r -> {
                var valor = Double.parseDouble(IO.readln("Digite o valor que deseja remover do cofrinho: "));
                r.valor -= valor;
            }
            case Dolar d -> {
                var valor = Double.parseDouble(IO.readln("Digite o valor que deseja remover do cofrinho: "));
                d.valor -= valor;
            }
            case Euro e -> {
                var valor = Double.parseDouble(IO.readln("Digite o valor que deseja remover do cofrinho: "));
                e.valor -= valor;
            }
        }
    }

    void listagemMoedas() {
        for (Moeda m : listaMoedas) {
            m.info();
        }
    }

    void totalConvertido() {
        var valorReal = listaMoedas.get(0).converter();
        var valorDolar = listaMoedas.get(1).converter();
        var valorEuro = listaMoedas.get(2).converter();
        var total = String.format("%.2f", valorReal + valorDolar + valorEuro);

        // IO.println("Valor total convertido: " + total);
        IO.println("Valor total convertido: " + total);
    }
}
