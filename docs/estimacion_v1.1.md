# Estimación de la v1.1

Fecha: 17 de diciembre de 2026, en la fase de Planning del proyecto «Ahorcado v1.1» (PSP0.1).

## Por qué se estima así
En la v1.0 estimé a ojo 320 minutos y tardé 126, una desviación del −60,6 %. En el informe intermedio planteé esta hipótesis:

> Si estimo la v1.1 con lo que tardé de verdad en la v1.0, en lugar de a ojo, la desviación entre el tiempo estimado y el real será menor del 25 %.

Por eso esta estimación sale de los datos reales de la v1.0:
- **Ritmo:** 130 LOC en 126 minutos = **61,9 LOC por hora**.
- **Reparto por fases:** Planning 14,3 %, Design 19,0 %, Code 27,8 %, Compile 8,7 %, Test 19,0 %, Postmortem 11,1 %.

Las LOC se cuentan igual que en la v1.0: con el contador de Process Dashboard sobre `src`, sin líneas en blanco ni comentarios.

## 1. Tamaño: LOC añadidas y modificadas por issue
Cada issue se compara con las clases que ya existen en la v1.0.

| Issue | Qué hace falta | Comparable en la v1.0 | LOC |
|---|---|---|---|
| #6 Alternar roles | Clase `Jugador`, parte de una clase `Competicion` que alterna quién propone la palabra, menú de modo y lectura de la palabra oculta en `Main` | `CatalogoPalabras` (20) y parte de `Main` (36) | 72 (62 nuevas + 10 modificadas) |
| #7 Acumular resultados | Marcador, mejor de cinco y ganador en `Competicion`; mostrar el marcador en `Main` | parecido a `Juego` (26) | 28 |
| #8 Letra repetida | Guardar las letras usadas en `Juego` y no contar la repetida como fallo; aviso en `Main` | ampliación pequeña de `Juego` | 15 (10 nuevas + 5 modificadas) |
| #9 Regresión | Pruebas manuales de la v1.0 con una lista documentada (no es código) | — | 0 |
| #10 Entrega de mediciones | JSON, release y zip (no es código) | — | 0 |
| **Total** | | | **115** |

## 2. Tiempo
115 LOC ÷ 61,9 LOC/h = 1,86 h = **111 minutos (1:51)**.

## 3. Reparto por fases

| Fase | % v1.0 | Plan v1.1 |
|---|---|---|
| Planning | 14,3 % | 0:16 |
| Design | 19,0 % | 0:21 |
| Code | 27,8 % | 0:31 |
| Compile | 8,7 % | 0:10 |
| Test | 19,0 % | 0:21 |
| Postmortem | 11,1 % | 0:12 |
| **Total** | | **1:51** |

Estos valores son los que figuran en el Project Plan Summary de la v1.1 (Time In Phase, columna Plan, y Program Size, A+M plan = 115).

## Cómo se comprobará
Al terminar la v1.1 se calculará la desviación = (real − 111) / 111 × 100. Si queda entre −25 % y +25 % (entre 83 y 139 minutos reales), la hipótesis se cumple. El análisis irá en el informe final (E4).

## Compromiso de la iteración
El 17 de diciembre la Iteración 2 tenía asignadas las issues #6, #7, #8, #9 y #10 (captura en `evidencias/compromiso_iteracion2_2026-12-17.png`). La iteración estaba planificada del 16 al 20 de diciembre; el trabajo empezó el 17.
