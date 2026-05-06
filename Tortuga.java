package Principal;

import java.util.Random;

public class Tortuga extends Animal {

    private Random rnd = new Random();

    public Tortuga() {
        super("Tortuga");
    }

    @Override
    protected void mover() {
        int i = rnd.nextInt(10) + 1;

        if (i >= 1 && i <= 5) {          // Avance rápido
            avanzar(3);
        } else if (i >= 6 && i <= 7) {  // Resbalón
            avanzar(-6);
        } else {                        // Avance lento
            avanzar(1);
        }
    }
}

