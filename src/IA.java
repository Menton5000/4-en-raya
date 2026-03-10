package src;

import java.util.Random;

public class IA {
    private Random random;

    public IA() {
        this.random = new Random();
    }

    public int elegirColumna(int columnas) {
        return random.nextInt(columnas);
    }
}
