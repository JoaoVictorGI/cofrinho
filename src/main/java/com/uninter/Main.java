package com.uninter;

public class Main {

    static void main() {
        var cofrinho = new Cofrinho();

        while (true) {
            var opcao = Integer.parseInt(IO.readln("""
                    COFRINHO:
                    1 - Adicionar moeda
                    2 - Remover moeda
                    3 - Listar moedas
                    4 - Calcular total convertido para real
                    5 - Sair
                    """));

            if (opcao == 1) {
                var moeda = Integer.parseInt(IO.readln("""
                        Qual moeda você deseja adicionar?
                        1 - Real
                        2 - Dólar
                        3 - Euro
                        """));

                // Verifica em qual das moedas o usuário deseja adicionar um valor
                if (moeda == 1) {
                    cofrinho.adicionar(cofrinho.listaMoedas.get(0));
                } else if (moeda == 2) {
                    cofrinho.adicionar(cofrinho.listaMoedas.get(1));
                } else if (moeda == 3) {
                    cofrinho.adicionar(cofrinho.listaMoedas.get(2));
                }
            } else if (opcao == 2) {
                var moeda = Integer.parseInt(IO.readln("""
                        Qual moeda você deseja remover?
                        1 - Real
                        2 - Dólar
                        3 - Euro
                        """));


                // Verifica qual das moedas o usuário deseja remover um valor
                if (moeda == 1) {
                    cofrinho.remover(cofrinho.listaMoedas.get(0));
                } else if (moeda == 2) {
                    cofrinho.remover(cofrinho.listaMoedas.get(1));
                } else if (moeda == 3) {
                    cofrinho.remover(cofrinho.listaMoedas.get(2));
                }
            } else if (opcao == 3) {
                for (Moeda m : cofrinho.listaMoedas) {
                    m.info();
                }
            } else if (opcao == 4) {
                cofrinho.totalConvertido();
            } else if (opcao == 5) {
                System.exit(0);
            } else {
                throw new RuntimeException("Digite um número válido!");
            }
        }
    }
}


