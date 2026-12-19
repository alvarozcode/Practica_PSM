# Practica_PSM

Práctica PSM de CMEPPS 2026/2027: juego del ahorcado en Java por consola, desarrollado en dos incrementos y medido con Process Dashboard (PSP0.1) y GitHub.

## Versión 1.0: partida contra el sistema
- El sistema elige al azar una palabra de una lista predefinida y la muestra con un guion por letra.
- El jugador escribe letras; las acertadas aparecen en todas sus posiciones.
- Cada fallo hace avanzar el dibujo del ahorcado, hasta un máximo de 6.
- La partida termina con victoria al adivinar la palabra o con derrota al llegar a 6 fallos (se muestra la palabra).

## Versión 1.1: dos jugadores
- Al arrancar se elige el modo: contra el sistema o dos jugadores.
- En el modo de dos jugadores, uno escribe la palabra secreta y el otro la adivina; los papeles se alternan en cada partida.
- El punto es para quien adivina la palabra o, si llega a 6 fallos, para quien la propuso. Gana el primero que llega a 3 puntos (al mejor de cinco).
- Repetir una letra ya dicha avisa y no cuenta como fallo.
- Solo se admiten letras de la A a la Z y la Ñ, sin tildes.

## Requisitos
- JDK 17 o superior (probado con JDK 25).

## Compilar y ejecutar
Desde la carpeta raíz del repositorio:

```
javac -encoding UTF-8 -d bin src/ahorcado/*.java
java -cp bin ahorcado.Main
```

Si en la consola de Windows las tildes o la "¡" salen mal, ejecutar antes `chcp 65001`.

En Eclipse: importar la carpeta como proyecto Java y ejecutar `Main.java` con *Run As → Java Application*.

## Estructura
- `src/ahorcado/`: código fuente (`Main`, `Juego`, `ResultadoJugada`, `Palabra`, `CatalogoPalabras`, `DibujoAhorcado`, `Competicion`, `Jugador`).
- `docs/`: requisitos y diseño de cada versión (casos de uso y diagrama de clases), estimación, pruebas de regresión y mediciones de la v1.1.
- `Plan_Medicion_PSM_E1_ÁlvaroZ.pdf`: plan de medición.
