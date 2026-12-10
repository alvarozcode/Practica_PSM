package ahorcado;

import java.util.Scanner;

/**
 * Punto de entrada del juego del ahorcado.
 */
public class Main {

    public static void main(String[] args) {
        Juego juego = new Juego(new CatalogoPalabras());
        DibujoAhorcado dibujo = new DibujoAhorcado();
        Scanner teclado = new Scanner(System.in);

        System.out.println("=== AHORCADO v1.0 ===");
        mostrarEstado(juego, dibujo);

        // La partida acaba al adivinar la palabra o al llegar a 6 fallos.
        while (juego.enCurso()) {
            char letra = pedirLetra(teclado);
            if (juego.jugarLetra(letra)) {
                System.out.println("¡Bien! La " + letra + " está en la palabra.");
            } else {
                System.out.println("La " + letra + " no está en la palabra.");
            }
            mostrarEstado(juego, dibujo);
        }

        System.out.println();
        if (juego.haGanado()) {
            System.out.println("¡VICTORIA! Has adivinado la palabra "
                    + juego.getPalabra().getSecreta() + " con "
                    + juego.getFallos() + " fallo(s).");
        } else {
            System.out.println("DERROTA. Has agotado los " + Juego.MAX_FALLOS
                    + " intentos. La palabra era " + juego.getPalabra().getSecreta() + ".");
        }

        teclado.close();
    }

    /** Muestra el dibujo, los fallos y la palabra con guiones. */
    private static void mostrarEstado(Juego juego, DibujoAhorcado dibujo) {
        System.out.println(dibujo.dibujar(juego.getFallos()));
        System.out.println("Fallos: " + juego.getFallos() + "/" + Juego.MAX_FALLOS);
        System.out.println("Palabra: " + juego.getPalabra().mostrar());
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
