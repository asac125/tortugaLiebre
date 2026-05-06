package Principal;

import java.util.Random;

public class Liebre extends Animal {

    private Random rnd = new Random();

    public Liebre() {
        super("Liebre");
    }

    @Override
    protected void mover() {
        int i = rnd.nextInt(10) + 1;

        if (i >= 1 && i <= 2) {          // Duerme
            avanzar(0);
        } else if (i >= 3 && i <= 4) {   // Gran salto
            avanzar(9);
        } else if (i == 5) {             // Gran resbalón
            avanzar(-12);
        } else if (i >= 6 && i <= 8) {   // Pequeño salto
            avanzar(1);
        } else {                         // Pequeño resbalón
            avanzar(-2);
        }
    }
}
