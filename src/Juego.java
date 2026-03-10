package src;

import java.util.Scanner;

public class Juego {
    private Tablero tablero;
    private IA ia;
    private Scanner sc;

    private int turno;
    private int rondasMaximas;
    private boolean juegoTerminado;
    private int numJugadoresReales;
    // private int numBots;
    private int numJugadores;

    public Juego(int filas, int columnas, int fichasEnRaya, int rondasMaximas, int numJugadoresReales, int numBots) {
        this.numJugadoresReales = numJugadoresReales;
        // this.numBots = numBots;
        this.numJugadores = numJugadoresReales + numBots;
        this.tablero = new Tablero(filas, columnas, fichasEnRaya, rondasMaximas, numJugadoresReales, numBots);
        this.ia = new IA();
        this.sc = new Scanner(System.in);
        this.turno = 1;
        this.rondasMaximas = rondasMaximas;
        this.juegoTerminado = false;

        // Comprobamos si el tablero es estándar
        if (filas == 6 && columnas == 7 && fichasEnRaya == 4 && rondasMaximas == 42 && numJugadores == 2) {
            System.out.println("Partida estándar de Cuatro en Raya Creada");
        } else {
            System.out.println(
                    "Partida personalizada de Cuatro en Raya Creada: " + filas + " filas, " + columnas + " columnas, "
                            + fichasEnRaya + " fichas en raya, " + numJugadores + " jugadores totales ("
                            + numJugadoresReales + " reales, " + numBots + " bots).");
        }
    }

    public void imprimirEstado() {
        System.out.println("══════════════════════════════════════");
        System.out.println(" Ronda: " + tablero.getRonda() + " / " + rondasMaximas);
        System.out.println(" Turno del Jugador: " + turno);
        System.out.println("══════════════════════════════════════");
        tablero.imprimir();
    }

    private int obtenerColumna() {
        if (turno <= numJugadoresReales) {
            // Turno del jugador humano real
            System.out.print(
                    "Jugador " + turno + ", elige columna (num negativos para retroceder en el tiempo n veces): ");
            return sc.nextInt();
        } else {
            // Turno de la IA (bots explícitos o relleno para que siempre haya oponente IA)
            int columna = ia.elegirColumna(tablero.getColumnas());
            System.out.println("Jugador " + turno + " (IA) elige columna: " + columna);
            System.out.println("Presiona Enter para continuar...");
            sc.nextLine();
            sc.nextLine();
            return columna;
        }
    }

    // Manejo de turnos
    private void cambiarTurno(int dirección) {
        if (dirección == 1) { // Turno siguiente
            turno = (turno % numJugadores) + 1;
        } else if (dirección == -1) { // Turno anterior
            turno = (turno - 2 + numJugadores) % numJugadores + 1;
        }
    }

    public void jugar() {
        while (!juegoTerminado) {
            imprimirEstado();

            int columna = obtenerColumna();

            // ENTRADA POSITIVA: JUGAR COLUMNA SELECCIONADA
            if (columna >= 0) {
                // Colocar ficha
                int fila = tablero.colocarFicha(columna, turno); // devuelve fila o -1 si la columna está llena

                // Si la columna estaba llena, repetir turno
                if (fila == -1) {
                    continue;
                }

                // Comprobar victoria
                if (tablero.comprobarVictoria(fila, columna)) {
                    imprimirEstado();
                    System.out.println("¡Jugador " + turno + " ha ganado!");
                    juegoTerminado = true;
                }

                // Comprobar empate
                else if (tablero.comprobarEmpate(rondasMaximas)) {
                    imprimirEstado();
                    System.out.println("Empate. Tablero lleno o rondas máximas alcanzadas.");
                    juegoTerminado = true;
                }
                if (!juegoTerminado) {
                    cambiarTurno(1);
                }
            }

            // ENTRADA NEGATIVA: RETROCEDER EN EL TIEMPO TANTAS RONDAS SELECCIONADAS
            if (columna < 0) {

                int retrocesos = -columna; // hacer positiva la entrada

                System.out.println("Retrocediendo en el tiempo " + retrocesos + " rondas...");

                for (int i = 0; i < retrocesos; i++) {
                    boolean exito = tablero.retrocederRonda();
                    if (exito) {
                        cambiarTurno(-1);
                    } else {
                        System.out.println("No se puede retroceder más. Ya estás en la primera ronda.");
                        break;
                    }
                }

            }

        }
    }

    public boolean isJuegoTerminado() {
        return juegoTerminado;
    }
}
