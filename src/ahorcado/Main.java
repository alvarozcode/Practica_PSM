package ahorcado;

import java.util.Scanner;

/**
 * Punto de entrada del juego del ahorcado.
 */
public class Main {

    private static final int LINEAS_OCULTAR = 50;

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        System.out.println("=== AHORCADO v1.1 ===");
        if (pedirModo(teclado) == 1) {
            modoContraSistema(teclado);
        } else {
            modoDosJugadores(teclado);
        }

        teclado.close();
    }

    /** Muestra el menú y devuelve 1 (contra el sistema) o 2 (dos jugadores). */
    private static int pedirModo(Scanner teclado) {
        System.out.println("1) Jugar contra el sistema");
        System.out.println("2) Dos jugadores (al mejor de cinco)");
        while (true) {
            System.out.print("Elige modo (1 o 2): ");
            String entrada = teclado.nextLine().trim();
            if (entrada.equals("1") || entrada.equals("2")) {
                return Integer.parseInt(entrada);
            }
            System.out.println("Opción no válida: escribe 1 o 2.");
        }
    }

    /** Modo de la v1.0: el sistema elige la palabra al azar. */
    private static void modoContraSistema(Scanner teclado) {
        jugarPartida(new Juego(new CatalogoPalabras()), teclado);
    }

    /** Dos jugadores en el mismo ordenador que se turnan para proponer. */
    private static void modoDosJugadores(Scanner teclado) {
        Jugador primero = new Jugador(pedirNombre(teclado, "Nombre del jugador 1: "));
        Jugador segundo = new Jugador(pedirNombre(teclado, "Nombre del jugador 2: "));
        Competicion competicion = new Competicion(primero, segundo);

        // Se juegan partidas hasta que un jugador llega a 3 puntos.
        while (!competicion.haTerminado()) {
            int partida = competicion.getPartidasJugadas() + 1;
            String propone = competicion.getProponente().getNombre();
            String adivina = competicion.getAdivinador().getNombre();
            System.out.println();
            System.out.println("--- Partida " + partida + ": propone " + propone
                    + ", adivina " + adivina + " ---");

            String secreta = pedirPalabraSecreta(teclado, propone);
            ocultarPantalla();
            System.out.println("Turno de " + adivina + ".");
            boolean adivinada = jugarPartida(new Juego(new Palabra(secreta)), teclado);

            competicion.registrarPartida(adivinada);
            System.out.println("Punto para " + (adivinada ? adivina : propone) + ".");
            System.out.println("Marcador: " + competicion.marcador());
        }

        System.out.println();
        System.out.println("¡" + competicion.getGanador().getNombre()
                + " gana la competición! Resultado final: " + competicion.marcador());
    }

    /** Juega una partida completa. Devuelve true si se adivina la palabra. */
    private static boolean jugarPartida(Juego juego, Scanner teclado) {
        DibujoAhorcado dibujo = new DibujoAhorcado();
        mostrarEstado(juego, dibujo);

        // La partida acaba al adivinar la palabra o al llegar a 6 fallos.
        while (juego.enCurso()) {
            char letra = pedirLetra(teclado);
            ResultadoJugada resultado = juego.jugarLetra(letra);
            if (resultado == ResultadoJugada.REPETIDA) {
                System.out.println("Ya has dicho la " + letra + ". No cuenta como fallo.");
            } else if (resultado == ResultadoJugada.ACIERTO) {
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
        return juego.haGanado();
    }

    /** Muestra el dibujo, los fallos y la palabra con guiones. */
    private static void mostrarEstado(Juego juego, DibujoAhorcado dibujo) {
        System.out.println(dibujo.dibujar(juego.getFallos()));
        System.out.println("Fallos: " + juego.getFallos() + "/" + Juego.MAX_FALLOS);
        System.out.println("Palabra: " + juego.getPalabra().mostrar());
    }

    /** Pide un nombre hasta que no esté vacío. */
    private static String pedirNombre(Scanner teclado, String mensaje) {
        while (true) {
            System.out.print(mensaje);
            String nombre = teclado.nextLine().trim();
            if (!nombre.isEmpty()) {
                return nombre;
            }
            System.out.println("El nombre no puede estar vacío.");
        }
    }

    /** Pide la palabra secreta: solo letras sin tilde, al menos 2 y sin espacios. */
    private static String pedirPalabraSecreta(Scanner teclado, String nombre) {
        while (true) {
            System.out.print(nombre + ", escribe la palabra secreta (que no mire tu rival): ");
            String palabra = teclado.nextLine().trim();
            if (palabra.length() >= 2 && palabra.chars().allMatch(c -> Palabra.esLetraValida((char) c))) {
                return palabra;
            }
            System.out.println("Palabra no válida: usa solo letras sin tilde, al menos 2 y sin espacios.");
        }
    }

    /** Desplaza la consola para que la palabra secreta deje de verse. */
    private static void ocultarPantalla() {
        for (int i = 0; i < LINEAS_OCULTAR; i++) {
            System.out.println();
        }
    }

    /**
     * Pide una letra por teclado hasta que se escriba una sola letra válida.
     * La devuelve en mayúsculas.
     */
    private static char pedirLetra(Scanner teclado) {
        while (true) {
            System.out.print("Introduce una letra: ");
            String entrada = teclado.nextLine().trim();
            if (entrada.length() == 1 && Palabra.esLetraValida(entrada.charAt(0))) {
                return Character.toUpperCase(entrada.charAt(0));
            }
            System.out.println("Entrada no válida: escribe una sola letra, sin tilde.");
        }
    }
}
