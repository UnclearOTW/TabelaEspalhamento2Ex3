package model;

import java.util.LinkedList;

public class HashModel {
    private LinkedList<Integer>[] tabela;
    private int tamanho;
    private final double A = (Math.sqrt(13) - 3) / 2;

    public HashModel(int tamanho) {
        this.tamanho = tamanho;
        tabela = new LinkedList[tamanho];
        for (int i = 0; i < tamanho; i++) {
            tabela[i] = new LinkedList<>();
        }
    }

    public int getTamanho() {
        return tamanho;
    }

    public LinkedList<Integer>[] getTabela() {
        return tabela;
    }

    public int hashDivisao(int valor) {
        return valor % tamanho;
    }

    public int hashMultiplicacao(int valor) {
        double resultado = valor * A;
        resultado = resultado - Math.floor(resultado);
        return (int) (tamanho * resultado);
    }
}
