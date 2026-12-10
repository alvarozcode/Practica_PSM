package ahorcado;

public class DibujoAhorcado {

	private static final String[] ETAPAS = {
	        "  +---+\n  |   |\n      |\n      |\n      |\n=======",
	        "  +---+\n  |   |\n  O   |\n      |\n      |\n=======",
	        "  +---+\n  |   |\n  O   |\n  |   |\n      |\n=======",
	        "  +---+\n  |   |\n  O   |\n /|   |\n      |\n=======",
	        "  +---+\n  |   |\n  O   |\n /|\\  |\n      |\n=======",
	        "  +---+\n  |   |\n  O   |\n /|\\  |\n /    |\n=======",
	        "  +---+\n  |   |\n  O   |\n /|\\  |\n / \\  |\n======="
	    };
	
	/** Devuelve el dibujo correspondiente a los fallos (0 = vacío, 6 = completo). */
    public String dibujar(int fallos) {
        int etapa = Math.max(0, Math.min(fallos, ETAPAS.length - 1));
        return ETAPAS[etapa];
    }

}
