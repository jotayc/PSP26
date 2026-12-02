import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

/**
 * Actividad 7.4 · el principal.
 */
public class LectoresEscritor {

    public static void main(String[] args) throws InterruptedException, IOException {
        Path fichero = Path.of("compartido.txt");
        Files.writeString(fichero, "");                     // empezar con el fichero vacío
        Control control = new Control();

        int cuantosLectores = 5;
        if (args.length > 0) {
            cuantosLectores = Integer.parseInt(args[0]);    // para probar con más lectores
        }
        Thread escritor = new Thread(new Escritor(control, fichero), "escritor");
        Thread[] lectores = new Thread[cuantosLectores];
        escritor.start();
        for (int i = 0; i < lectores.length; i++) {
            lectores[i] = new Thread(new Lector(control, fichero), "lector " + (i + 1));
            lectores[i].start();
        }
        escritor.join();
        for (Thread lector : lectores) {
            lector.join();
        }
        System.out.println("Fin");
    }
}
