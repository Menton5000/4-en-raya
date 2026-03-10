# Cuatro en Raya en Java

Este proyecto es una implementación ampliada y totalmente configurable del clásico Conecta 4, desarrollado como práctica de programación en Java. El objetivo principal es aplicar conceptos de programación orientada a objetos, modularidad y diseño flexible, permitiendo crear partidas personalizadas cambiando fácilmente parámetros como:

- Tamaño del tablero
- Número de jugadores humanos
- Número de bots
- Condición de victoria (n fichas en raya)
- Número máximo de rondas
- Variantes del juego (humano vs humano, humano vs CPU, Battle Royale de varios bots…)

El proyecto incluye varias configuraciones listas para ejecutar, pero también permite crear nuevas variantes modificando solo unas pocas líneas

## Características principales

- *Arquitectura modular*: Clases separadas para tablero, lógica del juego, IA y configuraciones.
- *Bots integrados: la IA elige columnas aleatoriamente, pero puede ampliarse fácilmente.
- *Soporte para múltiples jugadores*: De 2 a 13 jugadores
- *Tablero totalmente configurable*: Filas, columnas y condición de victoria.
- *Sistema de retroceso en el tiempo*: Permite deshacer jugadas introduciendo números negativos.
- *Tres modos incluidos*:
  - 2 jugadores humanos
  - Humano vs CPU
  - Battle Royale de 13 bots en tablero 10×15

## Controles

Escribe un número positico el la terminal para seleccionar la columna que se quiere jugar, empezando desde la 0 hasta la útlima columna.

Escribe un número negativo para ir ese número de rondas atrás en orden cronológico.

Los inputs deben de ser números enteros.

## Como Ejecutar

Compilar:

    javac src/main/java/*.java

Ejecutar una versión:

    java CuatroEnRaya2Jugadores
    java CuatroEnRayaContraCPU
    java CuatroEnRayaCPUBattleRoyale
