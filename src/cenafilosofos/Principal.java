package cenafilosofos;

import java.util.concurrent.Semaphore;

public class Principal {
    public static void main(String[] args) {
        final int NUM_FILOSOFOS = 5;

        // Uso un permiso por palillo (exclusión mutua) y true (cola FIFO) para evitar inanición
        Semaphore[] palillos = new Semaphore[NUM_FILOSOFOS];
        for (int i = 0; i < NUM_FILOSOFOS; i++) {
            palillos[i] = new Semaphore(1, true);
        }

        // Limito a N - 1 permisos  en este semáforo para evitar el interbloqueo
        Semaphore camarero = new Semaphore(NUM_FILOSOFOS - 1, true);

        System.out.println("=== INICIO DE LA CENA DE LOS FILOSOFOS ===");

        for (int i = 0; i < NUM_FILOSOFOS; i++) {
            int idFilosofo = i + 1;
            int indiceIzq = i;
            int indiceDer = (i + 1) % NUM_FILOSOFOS;

            Filosofo filosofo = new Filosofo(
                    idFilosofo,
                    palillos[indiceIzq],
                    palillos[indiceDer],
                    indiceIzq + 1,
                    indiceDer + 1,
                    camarero
            );

            Thread hilo = new Thread(filosofo, "Filosofo-" + idFilosofo);
            hilo.start();
        }
    }
}