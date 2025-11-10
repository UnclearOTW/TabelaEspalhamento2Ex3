package view;

import controller.HashController;
import model.TabelaHash;

public class Principal {
    public static void main(String[] args) {
        HashController h = new HashController();
        TabelaHash t = new TabelaHash(2);

        int[] v = h.gerarVetor(20);
        h.preencher(t, v);

        System.out.println("Vetor:");
        for (int n : v) {
            System.out.print(n + " ");
        }

        System.out.println("\n\nTabela Hash:");
        System.out.println("Posição 0 (Pares): " + t.getTabela()[0]);
        System.out.println("Posição 1 (Ímpares): " + t.getTabela()[1]);
    }
}
