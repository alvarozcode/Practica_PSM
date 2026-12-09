# Diseño v1.0 – Ahorcado

## 1. Revisión de requisitos
He comparado `requisitos_v1.0.txt` con el apartado 3.1 del enunciado, comprobando que cada requisito es claro y se puede probar.

- Los cuatro requisitos del enunciado están cubiertos (R1 → #2, R2 → #3, R3 → #4, R4 → #5).
- Resultado: sin defectos de requisitos.
- Aclaración: el enunciado no dice qué hacer si se escribe algo que no es una letra. Se decide en el apartado 6.

## 2. Casos de uso
![Casos de uso](casos_uso_v1.0.png)

Fuente: `casos_uso_v1.0.puml`

## 3. Clases
![Diagrama de clases](clases_v1.0.png)

Fuente: `clases_v1.0.puml`

## 4. Responsabilidades
- **CatalogoPalabras:** lista predefinida de palabras; devuelve una al azar.
- **Palabra:** palabra secreta y letras acertadas; se muestra con guiones (`_ A _ A`).
- **Juego:** reglas de la partida: fallos, máximo de 6, victoria y derrota.
- **DibujoAhorcado:** devuelve el muñeco en texto según los fallos (7 estados, de 0 a 6).
- **Main:** lee letras por teclado, muestra el estado y repite hasta terminar.

## 5. Flujo de una partida
1. Se elige una palabra al azar y se muestra con guiones.
2. El jugador introduce una letra.
3. Si está en la palabra, se revela en todas sus posiciones; si no, suma un fallo y avanza el dibujo.
4. Se repite hasta completar la palabra (victoria) o llegar a 6 fallos (derrota). En la derrota se muestra la palabra.

## 6. Decisiones
- Las letras se pasan a mayúsculas antes de comparar.
- Si se escribe algo que no es una sola letra, se avisa y se vuelve a pedir, sin contar fallo.
- En v1.0 una letra repetida se procesa como cualquier otra; evitar que consuma intento queda para v1.1 (#8).

## 7. Reparto por issues
- #2 → CatalogoPalabras y Palabra.mostrar (selección y guiones)
- #3 → Palabra.contiene / revelar (letras en todas sus posiciones)
- #4 → Juego (fallos) y DibujoAhorcado
- #5 → Juego.haGanado / haPerdido y bucle de partida en Main
