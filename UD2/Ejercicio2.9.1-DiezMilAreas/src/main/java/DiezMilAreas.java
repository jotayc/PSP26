import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

/**
 * Actividad 9.1.
 *
 * El trabajo de cada tarea es minúsculo, así que con un hilo por tarea casi todo
 * el tiempo se va en crear diez mil hilos. El pool crea solo cuatro y los
 * reutiliza: tarda bastante menos.
 */
public class DiezMilAreas {

    static final int TRIANGULOS = 10_000;

    public static void main(String[] args) throws InterruptedException {
        // Forma 1: un hilo por triángulo.
        long inicioHilos = System.currentTimeMillis();
        Thread[] hilos = new Thread[TRIANGULOS];
        for (int i = 0; i < TRIANGULOS; i++) {
            hilos[i] = new Thread(new AreaTarea());
            hilos[i].start();
        }
        for (Thread hilo : hilos) {
            hilo.join();
        }
        long msHilos = System.currentTimeMillis() - inicioHilos;

        // Forma 2: un pool de 4 hilos.
        long inicioPool = System.currentTimeMillis();
        ExecutorService pool = Executors.newFixedThreadPool(4);
        for (int i = 0; i < TRIANGULOS; i++) {
            pool.execute(new AreaTarea());
        }
        pool.shutdown();                                // sin esto, el programa no terminaría
        pool.awaitTermination(1, TimeUnit.MINUTES);
        long msPool = System.currentTimeMillis() - inicioPool;

        System.out.println("Un hilo por tarea: " + msHilos + " ms (" + TRIANGULOS + " hilos creados)");
        System.out.println("Pool de 4 hilos:   " + msPool + " ms (4 hilos creados)");
    }
}
