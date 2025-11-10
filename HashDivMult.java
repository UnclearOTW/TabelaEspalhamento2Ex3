package controller;

import model.HashModel;

public class HashDivMult {
    private HashModel tabela;

    public HashDivMult(int tamanho) {
        tabela = new HashModel(tamanho);
    }

    public void inserirDivisao(int valor) {
        int pos = tabela.hashDivisao(valor);
        tabela.getTabela()[pos].add(valor);
    }

    public void inserirMultiplicacao(int valor) {
        int pos = tabela.hashMultiplicacao(valor);
        tabela.getTabela()[pos].add(valor);
    }

    public void mostrar() {
        for (int i = 0; i < tabela.getTamanho(); i++) {
            System.out.print("Posição " + i + ": ");
            if (tabela.getTabela()[i].isEmpty()) {
                System.out.println("NULL");
            } else {
                for (int valor : tabela.getTabela()[i]) {
                    System.out.print(valor + " ");
                }
                System.out.println();
            }
        }
    }

    public HashDivMult readequar(int novoTamanho, boolean usarMultiplicacao) {
        HashDivMult novaTabela = new HashDivMult(novoTamanho);
        for (int i = 0; i < tabela.getTamanho(); i++) {
            for (int valor : tabela.getTabela()[i]) {
                if (usarMultiplicacao) {
                    novaTabela.inserirMultiplicacao(valor);
                } else {
                    novaTabela.inserirDivisao(valor);
                }
            }
        }
        return novaTabela;
    }
}
