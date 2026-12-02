# La Cena de los Filósofos

Este proyecto es mi solución en Java al problema clásico de concurrencia de la cena de los filósofos, usando semáforos para coordinar los hilos sin que se bloqueen.

## Cómo lo he resuelto

Para que los 5 filósofos puedan pensar y comer de forma ordenada, he organizado la sincronización así:

- **Un semáforo por palillo:** Cada palillo tiene 1 permiso, así me aseguro de que dos filósofos que están al lado nunca puedan coger el mismo palillo a la vez.
- **Un camarero para evitar bloqueos:** Si los 5 filósofos cogen su palillo izquierdo a la vez, nadie puede comer y se quedan bloqueados esperando. Para evitarlo, he añadido un semáforo camarero con 4 permisos. Al dejar pasar como máximo a 4 comensales a la vez, siempre hay al menos uno que consigue los dos palillos.
- **Sin inanición:** He activado el modo justo en todos los semáforos para que se respete el orden de llegada y ningún filósofo se quede esperando sin turno.
- **Liberación segura y consola limpia:** Todos los release van dentro de bloques finally para soltar siempre los palillos al terminar, y he usado synchronized en el método que imprime por pantalla para que no se mezclen los mensajes de los hilos.

## Archivos del proyecto

- `src/cenafilosofos/Filosofo.java`: Contiene la lógica de cada filósofo implementando Runnable con su ciclo de pensar, pedir turno, coger los palillos, comer y soltarlos.
- `src/cenafilosofos/Principal.java`: Crea los semáforos y arranca los 5 hilos.