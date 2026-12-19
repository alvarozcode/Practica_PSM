# Pruebas de regresión v1.1 – Ahorcado

Comprueban que lo que hacía la v1.0 sigue funcionando después de los cambios de la v1.1 (issue #9). Se ejecutan a mano en Eclipse, en el modo 1 (contra el sistema), a partir de los requisitos R1 a R4 de `requisitos_v1.0.txt`.

| Nº | Requisito | Qué se hace | Qué debe pasar | Resultado |
|---|---|---|---|---|
| P1 | R1 | Arrancar varias veces y elegir el modo 1 | La palabra sale con un guion por letra y no es siempre la misma | Correcto: 7 guiones en las dos; salieron TECLADO y CONSOLA |
| P2 | R2 | Acertar una letra que aparece varias veces en la palabra | Se muestra en todas sus posiciones y no suma fallo | Correcto: en CONSOLA, la O salió en sus dos posiciones |
| P3 | R3 | Escribir H, K, Q, X, Y y Z, que no están en ninguna palabra del catálogo | Cada letra suma un fallo y el dibujo avanza, de 1/6 a 6/6 | Correcto |
| P4 | R4 | Llegar al sexto fallo (final de P3) | La partida termina en derrota y se muestra la palabra | Correcto |
| P5 | R4 | Adivinar todas las letras de una palabra | La partida termina en victoria y se indican los fallos | Correcto: TECLADO con 1 fallo y CONSOLA con 2 |
| P6 | Diseño v1.0 | Escribir `7`, `AB` y pulsar Enter sin escribir nada | Avisa y vuelve a pedir la letra, sin sumar fallo | Correcto |
| P7 | Diseño v1.0 | Escribir una letra en minúscula | Se trata igual que en mayúscula | Correcto: la `a` se trató como `A` |

Único cambio esperado respecto a la v1.0: repetir una letra ya no cuenta como fallo (#8), y las letras con tilde no se admiten.

**Resultado (19 dic 2026):** las 7 pruebas son correctas. No se ha encontrado ningún defecto.
