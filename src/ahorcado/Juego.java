package ahorcado;

/**
 * Reglas de una partida: palabra secreta, fallos y máximo de intentos.
 */
public class Juego {

    public static final int MAX_FALLOS = 6;

    private final Palabra palabra;
    private int fallos;

    public Juego(CatalogoPalabras catalogo) {
        this(new Palabra(catalogo.palabraAleatoria()));
    }

    public Juego(Palabra palabra) {
        this.palabra = palabra;
        this.fallos = 0;
    }

    /**
     * Juega una letra. Si está en la palabra se revela y devuelve true;
     * si no, suma un fallo y devuelve false.
     */
    public boolean jugarLetra(char letra) {
        if (palabra.contiene(letra)) {
            palabra.revelar(letra);
            return true;
        }
        fallos++;
        return false;
    }

    public int getFallos() {
        return fallos;
    }

    public Palabra getPalabra() {
        return palabra;
    }

    /** Victoria: se han acertado todas las letras de la palabra. */
    public boolean haGanado() {
        return palabra.estaCompleta();
    }

    /** Derrota: se han agotado los intentos sin adivinar la palabra. */
    public boolean haPerdido() {
        return !haGanado() && fallos >= MAX_FALLOS;
    }

    /** La partida sigue mientras no se gane ni se pierda. */
    public boolean enCurso() {
        return !haGanado() && !haPerdido();
    }
}
