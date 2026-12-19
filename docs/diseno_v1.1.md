# Diseño v1.1 – Ahorcado

## 1. Revisión de requisitos
He comparado las issues #6 a #9 con el apartado 3.2 del enunciado y he escrito `requisitos_v1.1.txt`, comprobando que cada requisito es claro y se puede probar.

- Los cuatro requisitos del enunciado están cubiertos (R5 → #6, R6 → #7, R7 → #8, R8 → #9). La #10 es la entrega de mediciones, no un requisito del programa.
- **Defecto encontrado:** las issues #6 y #7 no decían cómo se gana cada partida del modo de dos jugadores (qué pasa si el que adivina no lo consigue) ni cuándo termina el «mejor de cinco». Con eso podía acabar en empate y no «determinar el ganador». Se resuelve en R6: si se adivina, el punto es para quien adivina; si no, para quien propuso; gana el primero que llega a 3. Registrado en Process Dashboard (introducido en Planning, eliminado en Design).

## 2. Casos de uso
![Casos de uso](casos_uso_v1.1.png)

Fuente: `casos_uso_v1.1.puml`

## 3. Clases
![Diagrama de clases](clases_v1.1.png)

Fuente: `clases_v1.1.puml`

## 4. Qué cambia respecto a la v1.0
Clases nuevas:
- **Jugador:** nombre y puntos de cada jugador en la competición.
- **Competicion:** los dos jugadores, quién propone en cada partida (se alterna), el marcador y el ganador (primero en llegar a 3).
- **ResultadoJugada** (enum): ACIERTO, FALLO o REPETIDA, para que `Main` sepa qué ha pasado con cada letra.

Clases modificadas:
- **Juego:** guarda las letras usadas; `jugarLetra()` devuelve `ResultadoJugada` y una letra repetida ya no suma fallo.
- **Main:** menú para elegir modo; la partida de la v1.0 pasa a un método `jugarPartida()` que usan los dos modos; lectura de la palabra secreta y ocultación de la pantalla.
- **Palabra:** `esLetraValida()`, que solo admite letras de la A a la Z y la Ñ.

Sin cambios: **CatalogoPalabras** y **DibujoAhorcado**.

## 5. Flujo
**Al arrancar:** se elige 1 (contra el sistema) o 2 (dos jugadores).

**Modo contra el sistema:** igual que la v1.0, pero una letra repetida avisa y no cuenta.

**Modo dos jugadores:**
1. Se piden los nombres de los dos jugadores.
2. El que propone escribe la palabra secreta (solo letras, al menos 2, sin espacios).
3. Se imprimen muchas líneas en blanco para que la palabra desaparezca de la pantalla.
4. El otro jugador juega la partida con las reglas de siempre.
5. El punto va a quien adivina si completa la palabra, o a quien propuso si se llega a 6 fallos. Se muestra el marcador.
6. Se cambian los papeles y se repite hasta que alguien llega a 3 puntos. Se anuncia el ganador.

## 6. Decisiones
- **Ocultar la palabra:** en una consola, y sobre todo en la de Eclipse, no se puede ocultar lo que se escribe. Tras leerla se imprimen 50 líneas en blanco para que suba fuera de la vista. Es la solución habitual en juegos de consola.
- **Sin tildes:** solo se admiten letras de la A a la Z y la Ñ, en la palabra propuesta y al jugar. Antes no estaba aclarado y con `CAMIÓN` la `O` contaba como fallo. Registrado como defecto en Process Dashboard (introducido en Design, eliminado en Code).
- **Palabra propuesta:** solo letras, mínimo 2, sin espacios, en mayúsculas. Si no cumple, se avisa y se vuelve a pedir.
- **Letra repetida (#8):** cuenta como repetida cualquier letra ya dicha en esa partida, acertada o fallada. Se avisa y no cambia ni los fallos ni el dibujo.
- **Primero en llegar a 3:** como cada partida da un punto a alguien, la competición termina como mucho en 5 partidas y siempre hay ganador.

## 7. Reparto por issues
- #6 → Jugador, Competicion (alternar proponente y adivinador), menú de modo, `pedirPalabraSecreta()`, `ocultarPantalla()` y `jugarPartida()` en Main.
- #7 → Competicion: `registrarPartida()`, marcador, `haTerminado()` y `getGanador()`; mostrar marcador y ganador en Main.
- #8 → Juego (letras usadas) y ResultadoJugada; aviso de letra repetida en Main.
- #9 → Lista de pruebas de regresión de la v1.0 (`pruebas_regresion_v1.1.md`) y su ejecución.
- #10 → Mediciones: LOC con el comparador, JSON, release v1.1 y zip.

## 8. Ajustes hechos al programar
El diagrama de clases y el apartado 4 recogen el código final. Respecto al diseño inicial:
- `Main` tiene además `pedirModo()` y `pedirNombre()`, y el diagrama incluye `mostrarEstado()`, que ya existía en la v1.0.
- `Competicion` tiene `marcador()`, que devuelve el marcador en texto.
- `Palabra` no iba a cambiar y ahora tiene `esLetraValida()`, por la regla de las tildes.
