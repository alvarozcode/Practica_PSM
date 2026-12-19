# Mediciones de la v1.1

Fecha: 19 de diciembre de 2026. Los tiempos, el tamaño y los defectos salen del proyecto «Ahorcado v1.1» de Process Dashboard (PSP0.1).

## Tiempo

| Fase | Plan (min) | Real (min) |
|---|---|---|
| Planning | 16 | 16 |
| Design | 21 | 26 |
| Code | 31 | 20 |
| Compile | 10 | 5 |
| Test | 21 | 21 |
| Postmortem | 12 | 9 |
| **Total** | **111** | **97** |

Desviación: (97 − 111) / 111 = **−12,6 %**.

### Corrección del registro de tiempos
Durante la issue #7 el reloj se quedó en pausa y Process Dashboard no guardó nada. Al revisar los datos ese mismo día, antes de publicar la versión, se añadieron a mano 5 minutos: 1 en Code, 1 en Compile y 3 en Test.

El total sale de las horas de los dos commits de la issue: `7163e08` (inicio, 10:24) y `56984df` (código ya probado, 10:29). El reparto entre fases es aproximado. En la bitácora, las tres entradas tienen un comentario que lo explica y figuran con la hora en que se anotaron (12:39), no con la del trabajo.

Sin esta corrección el total sería de 92 minutos, una desviación del −17,1 %.

## Tamaño
Contado con Process Dashboard, comparando la carpeta `src` de la v1.0 con la de la v1.1, sin líneas en blanco ni comentarios (`evidencias/loc_v1.1_2026-12-19.png`).

| Concepto | LOC |
|---|---|
| Base (v1.0) | 130 |
| Borradas | 2 |
| Modificadas | 8 |
| Añadidas | 120 |
| **Añadidas y modificadas** | **128** (plan: 115, +11,3 %) |
| **Total v1.1** | **248** |

Ritmo: 128 LOC en 97 minutos = **79,2 LOC por hora** (61,9 en la v1.0).

## Defectos

| Nº | Tipo | Introducido | Eliminado | Arreglo (min) | Qué pasó |
|---|---|---|---|---|---|
| 1 | Function | Planning | Design | 10,7 | Las issues #6 y #7 no decían quién gana una partida si no se adivina la palabra, ni cuándo termina el mejor de cinco |
| 2 | Function | Design | Code | 3,0 | Los requisitos no aclaraban qué hacer con las tildes |

No apareció ningún defecto en Compile ni en Test.

## Hipótesis
La hipótesis decía que, estimando con los datos reales de la v1.0, la desviación del tiempo sería menor del 25 %. Con un −12,6 %, **se cumple** (en la v1.0 fue del −60,6 %). También se cumpliría con los 92 minutos sin corregir. El análisis completo irá en el informe final.
