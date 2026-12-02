/**
 * Actividad 6.3 · el principal.
 *
 * El tiempo baja al subir el número de hilos hasta llegar al número de núcleos; a partir de ahí
 * los hilos se turnan en los mismos núcleos y casi no se gana nada.
 */
public class SumaConHilos {

    public static void main(String[] args) throws InterruptedException {
        long limite = Long.parseLong(args[0]);     // N del enunciado: hasta dónde se suma
        int numHilos = Integer.parseInt(args[1]);  // K del enunciado

        long inicio = System.currentTimeMillis();
        Tramo[] tramos = new Tramo[numHilos];
        Thread[] hilos = new Thread[numHilos];
        long trozo = limite / numHilos;
        for (int i = 0; i < numHilos; i++) {
            long desde = i * trozo + 1;
            // El último llega hasta limite: si la división no es exacta, el resto va con él.
            long hasta = (i + 1) * trozo;
            if (i == numHilos - 1) {
                hasta = limite;
            }
            tramos[i] = new Tramo(desde, hasta);
            hilos[i] = new Thread(tramos[i]);
            hilos[i].start();
        }
        long total = 0;
        for (int i = 0; i < numHilos; i++) {
            hilos[i].join();
            total = total + tramos[i].getSuma();
        }
        long ms = System.currentTimeMillis() - inicio;

        long formula = limite * (limite + 1) / 2;   // long: un resultado tan grande no cabe en un int
        System.out.println("Suma con " + numHilos + " hilos: " + total + " en " + ms + " ms");
        System.out.println("Fórmula:            " + formula);
        if (total == formula) {
            System.out.println("Coinciden");
        } else {
            System.out.println("NO coinciden");
        }
    }
}
