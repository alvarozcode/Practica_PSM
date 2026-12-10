# Practica_PSM

Práctica PSM de CMEPPS 2026/2027: juego del ahorcado en Java por consola, desarrollado en dos incrementos y medido con Process Dashboard (PSP0.1) y GitHub.

## Versión 1.0: partida contra el sistema
- El sistema elige al azar una palabra de una lista predefinida y la muestra con un guion por letra.
- El jugador escribe letras; las acertadas aparecen en todas sus posiciones.
- Cada fallo hace avanzar el dibujo del ahorcado, hasta un máximo de 6.
- La partida termina con victoria al adivinar la palabra o con derrota al llegar a 6 fallos (se muestra la palabra).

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
- `src/ahorcado/`: código fuente (`Main`, `Juego`, `Palabra`, `CatalogoPalabras`, `DibujoAhorcado`).
- `docs/`: requisitos y diseño de la v1.0 (casos de uso y diagrama de clases).
- `Plan_Medicion_PSM_E1_ÁlvaroZ.pdf`: plan de medición.
