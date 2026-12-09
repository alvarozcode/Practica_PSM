package ahorcado;

/**
 * Punto de entrada del juego del ahorcado.
 */
public class Main {

    public static void main(String[] args) {
        CatalogoPalabras catalogo = new CatalogoPalabras();
        Palabra palabra = new Palabra(catalogo.palabraAleatoria());

        System.out.println("=== AHORCADO v1.0 ===");
        System.out.println("Palabra (" + palabra.longitud() + " letras): " + palabra.mostrar());
    }
}
