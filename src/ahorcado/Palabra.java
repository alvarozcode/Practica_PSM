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

    /** Letras admitidas en el juego: de la A a la Z y la Ñ, sin tildes. */
    public static boolean esLetraValida(char letra) {
        char mayuscula = Character.toUpperCase(letra);
        return (mayuscula >= 'A' && mayuscula <= 'Z') || mayuscula == 'Ñ';
    }

    /** Indica si la letra aparece en la palabra (sin distinguir mayúsculas). */
    public boolean contiene(char letra) {
        return secreta.indexOf(Character.toUpperCase(letra)) >= 0;
    }

    /**
     * Marca la letra como acertada, de modo que se muestre en todas
     * las posiciones donde aparece. Si no está en la palabra, no hace nada.
     */
    public void revelar(char letra) {
        char mayuscula = Character.toUpperCase(letra);
        if (contiene(mayuscula)) {
            acertadas.add(mayuscula);
        }
    }

    /** Indica si ya se han acertado todas las letras de la palabra. */
    public boolean estaCompleta() {
        for (int i = 0; i < secreta.length(); i++) {
            if (!acertadas.contains(secreta.charAt(i))) {
                return false;
            }
        }
        return true;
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
