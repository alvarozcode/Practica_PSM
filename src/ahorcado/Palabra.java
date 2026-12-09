package ahorcado;

import java.util.HashSet;
import java.util.Set;

/**
 * Palabra secreta de la partida y letras acertadas hasta el momento.
 */
public class Palabra {

    private final String secreta;
    private final Set<Character> acertadas;

    public Palabra(String secreta) {
        if (secreta == null || secreta.isBlank()) {
            throw new IllegalArgumentException("La palabra no puede estar vacía");
        }
        this.secreta = secreta.toUpperCase();
        this.acertadas = new HashSet<>();
    }

    /**
     * Muestra la palabra con un guion por cada letra no acertada,
     * separando las posiciones con un espacio. Ejemplo: "_ _ _ _".
     */
    public String mostrar() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < secreta.length(); i++) {
            char c = secreta.charAt(i);
            sb.append(acertadas.contains(c) ? c : '_');
            if (i < secreta.length() - 1) {
                sb.append(' ');
            }
        }
        return sb.toString();
    }

    public String getSecreta() {
        return secreta;
    }

    public int longitud() {
        return secreta.length();
    }
}
