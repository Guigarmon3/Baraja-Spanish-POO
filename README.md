# BlackJack · Baraja Española (POO en Java)

Juego de blackjack por consola escrito en Java para practicar programación orientada a objetos: baraja de 52 cartas, jugadores, reparto inicial, turnos para pedir o plantarse, banca (croupier) y comparación final de puntuaciones.

## Clases

| Archivo | Responsabilidad |
| :--- | :--- |
| `Carta.java` | Una carta con su número (1–13) y su palo (`CORAZONES`, `DIAMANTES`, `TREBOLES`, `PICAS`). `toString()` devuelve la carta con su símbolo (`A♠`, `Q♥`, `7♦`…). |
| `Baraja.java` | Baraja de 52 cartas (4 palos × 13 números). `Barajar()` la mezcla, `arriba()` reparte la siguiente carta y `toString()` muestra la baraja completa. |
| `Usuario.java` | Un jugador: nombre, cartas recibidas y `total` de la mano. `anyadir(Carta)` suma la carta al total. |
| `Main.java` | Punto de entrada: pide cuántos jugadores hay y sus nombres, reparte dos cartas a cada uno, gestiona los turnos (`1` = plantarse, `2` = pedir) y juega la mano de la banca. |

## Reglas implementadas

- Los números 2–10 valen su valor; las figuras (J, Q, K, es decir 11–13) valen 10.
- El As vale 1 en `Usuario.anyadir`; en el reparto inicial se aplica además la regla especial de sumar 10 cuando hay un As (dos As iniciales = victoria directa).
- Pasarse de 21 es perder (se indica por cuánto).
- Al final, la banca pide cartas hasta superar la puntuación máxima de los jugadores que no se han pasado; después se compara cada jugador con la banca (`Victoria`, `Empate` o `Derrota`).

## Cómo compilar y jugar

Requisitos: JDK 17 o superior.

```bash
javac -encoding UTF-8 -d out *.java
java -cp out BlackJack.Main
```

El programa pide los jugadores por teclado y muestra el resultado de cada mano en la consola.

## Estado

Proyecto de práctica de 1.º de DAM (IES La Vereda). La lógica está separada en clases para poder seguir ampliándolo (más reglas, apuestas, interfaz gráfica, etc.).
