import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Random;

/**
 * Actividad 7.4 · un lector: lee el fichero cuatro veces.
 */
public class Lector implements Runnable {

    private final Control control;
    private final Path fichero;

    public Lector(Control control, Path fichero) {
        this.control = control;
        this.fichero = fichero;
    }

    @Override
    public void run() {
        Random azar = new Random();
        String yo = Thread.currentThread().getName();
        try {
            for (int i = 0; i < 4; i++) {
                control.empezarLectura();
                try {
                    System.out.println(yo + " entra (leyendo ahora: " + control.getLeyendo() + ")");
                    String contenido = Files.readString(fichero);
                    Thread.sleep(500);                      // leer lleva un rato
                    System.out.println(yo + " sale; ha leído: " + contenido);
                } catch (IOException e) {
                    System.out.println(yo + " no puede leer: " + e);
                } finally {
                    control.terminarLectura();              // si no saliera, el escritor esperaría siempre
                }
                Thread.sleep(2000 + azar.nextInt(3001));    // de 2 a 5 segundos
            }
        } catch (InterruptedException e) {
            System.out.println(yo + " interrumpido: termino");
        }
    }
}
