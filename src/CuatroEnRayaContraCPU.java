package src;

public class CuatroEnRayaContraCPU {
    // Esta configuración corresponde a un juego de Cuatro en Raya clásico entre un
    // jugador humano y un bot.
    public static void main(String[] args) {

        // Configuración del juego
        int filas = 6;
        int columnas = 7;
        int fichasEnRaya = 4;
        int rondasMaximas = 42;
        int numJugadores = 1;
        int numBots = 1;

        // Nuevo Juego
        Juego juego = new Juego(filas, columnas, fichasEnRaya, rondasMaximas, numJugadores, numBots);

        // Comenzar Juego
        juego.jugar();
    }
}
