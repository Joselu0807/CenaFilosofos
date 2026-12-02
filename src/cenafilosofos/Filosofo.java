package cenafilosofos;
import java.util.concurrent.Semaphore;
import java.util.concurrent.ThreadLocalRandom;

// Implemento Runnable porque cada filósofo va a correr como un hilo independiente
public class Filosofo implements Runnable {
    private final int id;
    private final Semaphore palilloIzq;
    private final Semaphore palilloDer;
    private final int numPalilloIzq;
    private final int numPalilloDer;
    private final Semaphore camarero;

    // Recibo por constructor su número de filósofo, sus dos palillos y el semáforo del camarero
    public Filosofo(int id, Semaphore palilloIzq, Semaphore palilloDer,
                    int numPalilloIzq, int numPalilloDer, Semaphore camarero) {
        this.id = id;
        this.palilloIzq = palilloIzq;
        this.palilloDer = palilloDer;
        this.numPalilloIzq = numPalilloIzq;
        this.numPalilloDer = numPalilloDer;
        this.camarero = camarero;
    }
    @Override
    public void run() {
        try {

            for (int ciclo = 1; ciclo <= 3; ciclo++) {
                pensar();
                comer();
            }
            imprimirEstado("Filosofo " + id + " ha terminado de cenar y se levanta de la mesa.");
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            imprimirEstado("Filosofo " + id + " ha sido interrumpido.");
        }
    }
    private void pensar() throws InterruptedException {
        imprimirEstado("Filosofo " + id + " esta pensando");
        // Simulo el tiempo que tarda pensando con una pausa aleatoria
        Thread.sleep(ThreadLocalRandom.current().nextInt(500, 1200));
    }

    private void comer() throws InterruptedException {
        imprimirEstado("Filosofo " + id + " esta hambriento");

        // Primero le pido permiso al camarero. Como solo deja entrar a 4 a la vez,
        // me aseguro de que nunca se queden los 5 con un palillo en la mano bloqueados
        camarero.acquire();
        try {
            //  Cojoel palillo izquierdo (exclusión mutua: solo 1 permiso)
            palilloIzq.acquire();
            try {
                // Aqui cojo el palillo derecho
                palilloDer.acquire();
                try {
                    // Ya tengo los dos palillos, así que empiezo a comer
                    imprimirEstado("Filosofo " + id + " esta comiendo (palillos: "
                            + numPalilloIzq + ", " + numPalilloDer + ")");
                    Thread.sleep(ThreadLocalRandom.current().nextInt(600, 1300));
                } finally {
                    palilloDer.release();
                }
            } finally {
                palilloIzq.release();
            }
        } finally {
            // Aviso al camarero de que dejo mi sitio libre para que pueda pasar otro compañero
            camarero.release();
        }

        imprimirEstado("Filosofo " + id + " ha terminado de comer, palillos libres: "
                + numPalilloIzq + ", " + numPalilloDer);
    }
    //Uso synchronized para que los mensajes de los distintos hilos no se pisen ni salgan cortados al imprimirse a la vez
    private static synchronized void imprimirEstado(String mensaje) {
        System.out.println(mensaje);
    }
}
