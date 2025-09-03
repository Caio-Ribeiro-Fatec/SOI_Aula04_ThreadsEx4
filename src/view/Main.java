package view;

import controller.Sapo;

public class Main {
    public static void main(String[] args) {
        int distancia = 50; // metros
        int puloMaximo = 5; // metros

        System.out.println("Corrida de Sapos começou! Distância: " + distancia + " metros\n");

        // cria e inicia 5 threads (sapos)
        for (int i = 1; i <= 5; i++) {
            Sapo sapo = new Sapo("Sapo " + i, distancia, puloMaximo);
            sapo.start();
        }
    }
}
