package src;

public class CuatroEnRayaCPUBattleRoyale {
    // Esta configuración corresponde a un juego de "Cuatro" en Raya en un tablero
    // 10x15 con 13 bots y condición de hacer tres fichas en raya.
    public static void main(String[] args) {

        // Configuración del juego
        int filas = 10;
        int columnas = 15;
        int fichasEnRaya = 3;
        int rondasMaximas = 120;
        int numJugadores = 0;
        int numBots = 13;

        // Nuevo Juego
        Juego juego = new Juego(filas, columnas, fichasEnRaya, rondasMaximas, numJugadores, numBots);

        // Comenzar Juego
        juego.jugar();
    }
}
