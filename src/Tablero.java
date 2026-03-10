package src;

public class Tablero {

    private int filas; // num filas
    private int columnas; // num columnas
    private int fichasEnRaya; // por defecto es 4, de ahí en 4 en raya
    private char[][] tablero; // matriz del tablero
    private int[] historialJugadas; // para guardar jugadas pasadas
    private int ronda; // ronda actual
    private int numJugadores; // total
    private int numJugadoresReales; // humanos
    private int numBots; // bots

    private final char[] fichaCasillas = { '-', 'o', 'x', '+', '*', '#', '@', '&', '!', '$', '%', '~', '=', '^' };

    // Códigos ANSI para colores de texto
    private final String[] coloresJugadores = {
            "\u001B[0m", // Reset (para vacío)
            "\u001B[31m", // Rojo (Jugador 1)
            "\u001B[93m", // Amarillo Brillante (Jugador 2)
            "\u001B[32m", // Verde (Jugador 3)
            "\u001B[34m", // Azul (Jugador 4)
            "\u001B[35m", // Magenta (Jugador 5)
            "\u001B[36m", // Cyan (Jugador 6)
            "\u001B[37m", // Blanco (Jugador 7)
            "\u001B[91m", // Rojo Intenso (Jugador 8)
            "\u001B[33m", // Amarillo Oscuro (Jugador 9)
            "\u001B[92m", // Verde Intenso (Jugador 10)
            "\u001B[94m", // Azul Intenso (Jugador 11)
            "\u001B[95m", // Magenta Intenso (Jugador 12)
            "\u001B[96m" // Cyan Intenso (Jugador 13)
    };

    private final char vacio = fichaCasillas[0];

    public Tablero(int filas, int columnas, int fichasEnRaya, int rondasMaximas, int numJugadoresReales, int numBots) {
        this.filas = filas;
        this.columnas = columnas;
        this.fichasEnRaya = fichasEnRaya;
        this.numJugadoresReales = numJugadoresReales;
        this.numBots = numBots;
        this.numJugadores = numJugadoresReales + numBots;
        this.tablero = new char[filas][columnas];
        this.historialJugadas = new int[rondasMaximas];
        this.ronda = 0;

        if (numJugadores < 2 || numJugadores > fichaCasillas.length - 1) {
            throw new IllegalArgumentException(
                    "El número de jugadores debe estar entre 2 y " + (fichaCasillas.length - 1));
        }

        inicializarTablero();
        System.out.println("Tablero creado");
    }

    private void inicializarTablero() {
        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columnas; j++) {
                tablero[i][j] = vacio;
            }
        }
    }

    public void imprimir() {
        // Encabezado con números de columna
        System.out.print("   ");
        for (int j = 0; j < columnas; j++) {
            System.out.print(" " + j + "  ");
        }
        System.out.println();

        // Línea superior
        System.out.print("  ");
        for (int j = 0; j < columnas; j++) {
            System.out.print("----");
        }
        System.out.println("-");

        // Filas del tablero
        for (int i = 0; i < filas; i++) {
            System.out.print("  ");
            for (int j = 0; j < columnas; j++) {
                char ficha = tablero[i][j];
                String color = obtenerColorParaFicha(ficha);
                System.out.print("| " + color + ficha + "\u001B[0m ");
            }
            System.out.println("|");

            // Separador entre filas
            System.out.print("  ");
            for (int j = 0; j < columnas; j++) {
                System.out.print("----");
            }
            System.out.println("-");
        }
        System.out.println();
    }

    private String obtenerColorParaFicha(char ficha) {
        if (ficha == vacio) {
            return coloresJugadores[0];
        }

        // Encontrar el índice del jugador basado en la ficha
        for (int i = 1; i < fichaCasillas.length; i++) {
            if (fichaCasillas[i] == ficha) {
                return coloresJugadores[i % coloresJugadores.length];
            }
        }

        return coloresJugadores[0]; // Por defecto, sin color
    }

    public int colocarFicha(int columna, int turno) {
        // Validar columna
        if (columna < 0 || columna >= columnas) {
            System.out.println("Columna inválida.");
            return -1;
        }

        // Buscar hueco desde abajo
        for (int fila = filas - 1; fila >= 0; fila--) {
            if (tablero[fila][columna] == vacio) {
                // Colocar ficha según turno (turno va de 1 a numJugadores)
                char ficha = fichaCasillas[turno];
                tablero[fila][columna] = ficha;

                // Actualizar estado
                historialJugadas[ronda] = columna;
                ronda++;

                System.out.println();

                return fila;
            }
        }

        // Si no hay hueco
        System.out.println("Columna llena. Intenta otra.");
        return -1;
    }

    private int contarEnDireccion(int fila, int columna, int df, int dc, char ficha) {
        int contador = 0;
        int f = fila + df; // fila a comprobar
        int c = columna + dc; // columna a comprobar

        while (f >= 0 && f < filas && c >= 0 && c < columnas && tablero[f][c] == ficha) {
            contador++; // sumar contador
            f += df; // siguiente fila
            c += dc; // siguiente columna
        }
        return contador;

    }

    public boolean comprobarVictoria(int fila, int columna) {
        char ficha = tablero[fila][columna];

        // Horizontal ( derecha, izquierda, la propia ficha)
        if (contarEnDireccion(fila, columna, 0, 1, ficha) +
                contarEnDireccion(fila, columna, 0, -1, ficha) + 1 >= fichasEnRaya) {
            return true;
        }

        // Vertical ( arriba, abajo, la propia ficha)
        if (contarEnDireccion(fila, columna, 1, 0, ficha) +
                contarEnDireccion(fila, columna, -1, 0, ficha) + 1 >= fichasEnRaya) {
            return true;
        }

        // Diagonal y = x ( abajo derecha, arriba izquierda, la propia ficha)
        if (contarEnDireccion(fila, columna, 1, 1, ficha) +
                contarEnDireccion(fila, columna, -1, -1, ficha) + 1 >= fichasEnRaya) {
            return true;
        }

        // Diagonal y = -x ( arriba derecha, abajo izquierda, la propia ficha)
        if (contarEnDireccion(fila, columna, 1, -1, ficha) +
                contarEnDireccion(fila, columna, -1, 1, ficha) + 1 >= fichasEnRaya) {
            return true;
        }

        return false;
    }

    public boolean comprobarEmpate(int rondasMaximas) {
        // Condición 1: el tablero está lleno
        if (ronda >= filas * columnas) {
            return true;
        }

        // Condición 2: se alcanzó el número máximo de rondas permitidas
        if (ronda >= rondasMaximas) {
            return true;
        }

        return false;
    }

    public int getRonda() {
        return ronda;
    }

    public int getFilas() {
        return filas;
    }

    public int getColumnas() {
        return columnas;
    }

    public int getNumJugadores() {
        return numJugadores;
    }

    public char getFichaJugador(int jugador) {
        return fichaCasillas[jugador];
    }

    public int getNumJugadoresReales() {
        return numJugadoresReales;
    }

    public int getNumBots() {
        return numBots;
    }

    public boolean retrocederRonda() {
        // No hay rondas previas
        if (ronda <= 0) {
            return false;
        }

        //

        // Retroceder la ronda y obtener la columna jugada en esa ronda
        ronda--;
        int columna = historialJugadas[ronda];

        if (columna < 0 || columna >= columnas) { // columna inválida (esto no debería ocurrir nunca, ya se comprobó al
                                                  // colocar)
            return false;
        }

        // Buscar la primera ficha no vacía desde arriba y eliminarla
        for (int fila = 0; fila < filas; fila++) {
            if (tablero[fila][columna] != vacio) {
                tablero[fila][columna] = vacio;
                return true;
            }
        }

        return false;
    }
}
