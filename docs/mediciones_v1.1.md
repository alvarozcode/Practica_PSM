# Mediciones de la v1.1

Fecha: 19 de diciembre de 2026. Los tiempos, el tamaño y los defectos salen del proyecto «Ahorcado v1.1» de Process Dashboard (PSP0.1).

## Tiempo

| Fase | Plan (min) | Real (min) |
|---|---|---|
| Planning | 16 | 16 |
| Design | 21 | 26 |
| Code | 31 | 19 |
| Compile | 10 | 4 |
| Test | 21 | 18 |
| Postmortem | 12 | 9 |
| **Total** | **111** | **92** |

Desviación: (92 − 111) / 111 = **−17,1 %**.

### Dato que falta: el tiempo de la issue #7
Durante la issue #7 el reloj se quedó en pausa y Process Dashboard no guardó nada, así que su tiempo **no está disponible** y los 92 minutos se quedan algo cortos. Por las horas de sus commits (`7163e08`, inicio, 10:24; `56984df`, código ya probado, 10:29) faltan unos 5 minutos.

Llegué a añadirlos a mano el mismo día, pero los quité y recuperé el registro original, porque en el plan de medición (apartados 2.1 y 4) me comprometí a no reconstruir datos después. Con ellos serían unos 97 minutos, una desviación del −12,6 %.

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

Ritmo: 128 LOC en 92 minutos = **83,5 LOC por hora** (61,9 en la v1.0). Sale algo alto, porque falta el tiempo de la #7.

## Defectos

| Nº | Tipo | Introducido | Eliminado | Arreglo (min) | Qué pasó |
|---|---|---|---|---|---|
| 1 | Function | Planning | Design | 10,7 | Las issues #6 y #7 no decían quién gana una partida si no se adivina la palabra, ni cuándo termina el mejor de cinco |
| 2 | Function | Design | Code | 3,0 | Los requisitos no aclaraban qué hacer con las tildes |

No apareció ningún defecto en Compile ni en Test.

## Hipótesis
La hipótesis decía que, estimando con los datos reales de la v1.0, la desviación del tiempo sería menor del 25 %. Con un −17,1 %, **se cumple** (en la v1.0 fue del −60,6 %). También se cumpliría sumando los 5 minutos que faltan. El análisis completo irá en el informe final.
