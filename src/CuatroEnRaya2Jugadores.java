package src;

public class CuatroEnRaya2Jugadores {
    // Esta configuración corresponde a un juego de Cuatro en Raya clásico entre dos
    // jugadores humanos.
    public static void main(String[] args) {

        // Configuración del juego
        int filas = 6;
        int columnas = 7;
        int fichasEnRaya = 4;
        int rondasMaximas = 42;
        int numJugadores = 2;
        int numBots = 0;

        // Nuevo Juego
        Juego juego = new Juego(filas, columnas, fichasEnRaya, rondasMaximas, numJugadores, numBots);

        // Comenzar Juego
        juego.jugar();
    }
}
