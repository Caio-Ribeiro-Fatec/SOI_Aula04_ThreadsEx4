package controller;

public class Sapo extends Thread {
    private static int colocacaoGlobal = 1; // usado para definir ordem de chegada
    private static final Object lock = new Object(); // trava para sincronizar chegadas

    private String nome;
    private int distanciaMaxima;
    private int puloMaximo;

    public Sapo(String nome, int distanciaMaxima, int puloMaximo) {
        this.nome = nome;
        this.distanciaMaxima = distanciaMaxima;
        this.puloMaximo = puloMaximo;
    }

    public void run() {
        int percorrido = 0;

        while (percorrido < distanciaMaxima) {
            int pulo = (int) (Math.random() * puloMaximo);
            percorrido += pulo;
            if (percorrido > distanciaMaxima) {
                percorrido = distanciaMaxima;
            }

            System.out.println(nome + " pulou " + pulo + " metros. Total percorrido: " + percorrido);

            try {
                Thread.sleep(200); // tempo entre pulos
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        // sincroniza para definir colocação
        synchronized (lock) {
            System.out.println(nome + " chegou em " + colocacaoGlobal + "o lugar!");
            colocacaoGlobal++;
        }
    }
}
