package ahorcado;

import java.util.Scanner;

/**
 * Punto de entrada del juego del ahorcado.
 */
public class Main {

    public static void main(String[] args) {
        CatalogoPalabras catalogo = new CatalogoPalabras();
        Palabra palabra = new Palabra(catalogo.palabraAleatoria());
        Scanner teclado = new Scanner(System.in);

        System.out.println("=== AHORCADO v1.0 ===");
        System.out.println("Palabra (" + palabra.longitud() + " letras): " + palabra.mostrar());

        // De momento la partida sigue hasta adivinar la palabra;
        // los fallos y la derrota llegan con las issues #4 y #5.
        while (!palabra.estaCompleta()) {
            char letra = pedirLetra(teclado);
            if (palabra.contiene(letra)) {
                palabra.revelar(letra);
                System.out.println("¡Bien! La " + letra + " está en la palabra.");
            } else {
                System.out.println("La " + letra + " no está en la palabra.");
            }
            System.out.println("Palabra: " + palabra.mostrar());
        }

        System.out.println("Has adivinado la palabra: " + palabra.getSecreta());
        teclado.close();
    }

    /**
     * Pide una letra por teclado hasta que se escriba una sola letra válida.
     * La devuelve en mayúsculas.
     */
    private static char pedirLetra(Scanner teclado) {
        while (true) {
            System.out.print("Introduce una letra: ");
            String entrada = teclado.nextLine().trim();
            if (entrada.length() == 1 && Character.isLetter(entrada.charAt(0))) {
                return Character.toUpperCase(entrada.charAt(0));
            }
            System.out.println("Entrada no válida: escribe una sola letra.");
        }
    }
}
