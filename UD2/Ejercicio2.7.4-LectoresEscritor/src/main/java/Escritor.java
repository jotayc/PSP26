import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Random;

/**
 * Actividad 7.4 · el escritor: añade un dato al fichero cinco veces.
 */
public class Escritor implements Runnable {

    private final Control control;
    private final Path fichero;

    public Escritor(Control control, Path fichero) {
        this.control = control;
        this.fichero = fichero;
    }

    @Override
    public void run() {
        Random azar = new Random();
        try {
            for (int i = 1; i <= 5; i++) {
                long antes = System.currentTimeMillis();
                control.empezarEscritura();
                long espera = System.currentTimeMillis() - antes;
                try {
                    System.out.println("ESCRITOR entra, tras esperar " + espera + " ms");
                    // Se lee lo que había y se vuelve a escribir con el dato nuevo detrás.
                    String contenido = Files.readString(fichero);
                    Files.writeString(fichero, contenido + "dato" + i + " ");
                    Thread.sleep(300);                      // escribir lleva un rato
                    System.out.println("ESCRITOR sale");
                } catch (IOException e) {
                    System.out.println("El escritor no puede escribir: " + e);
                } finally {
                    control.terminarEscritura();            // pase lo que pase, se sale
                }
                Thread.sleep(1000 + azar.nextInt(2001));    // de 1 a 3 segundos
            }
        } catch (InterruptedException e) {
            System.out.println("Escritor interrumpido: termino");
        }
    }
}
