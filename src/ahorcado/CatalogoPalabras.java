package ahorcado;

import java.util.List;
import java.util.Random;

/**
 * Conjunto predefinido de palabras del juego.
 */
public class CatalogoPalabras {

    private final List<String> palabras;
    private final Random random;

    public CatalogoPalabras() {
        this(List.of(
                "CASA", "PERRO", "GATO", "ORDENADOR", "TECLADO",
                "VENTANA", "PROGRAMA", "CALIDAD", "MEDIDA", "PROCESO",
                "JAVA", "CONSOLA", "PANTALLA", "SOFTWARE", "PRUEBA"));
    }

    public CatalogoPalabras(List<String> palabras) {
        if (palabras == null || palabras.isEmpty()) {
            throw new IllegalArgumentException("El catálogo necesita al menos una palabra");
        }
        this.palabras = List.copyOf(palabras);
        this.random = new Random();
    }

    /** Devuelve una palabra del catálogo elegida al azar, en mayúsculas. */
    public String palabraAleatoria() {
        return palabras.get(random.nextInt(palabras.size())).toUpperCase();
    }

    public int tamano() {
        return palabras.size();
    }
}
