package Principal;

/**
 * Hello world!
 */
public class Carrera {

    public static void main(String[] args) {

        Tortuga tortuga = new Tortuga();
        Liebre liebre = new Liebre();

        Thread t1 = new Thread(tortuga);
        Thread t2 = new Thread(liebre);

        System.out.println("--- COMIENZA LA CARRERA ---");

        t1.start();
        t2.start();

        // Supervisión de la carrera
        while (!tortuga.haTerminado() && !liebre.haTerminado()) {
            try {
                Thread.sleep(200); // evitar bucle ocupado
            } catch (InterruptedException e) {}
        }

        System.out.println("\n--- RESULTADO ---");

        if (tortuga.getPosicion() == 70 && liebre.getPosicion() == 70) {
            System.out.println("--- Empate ---");
        } else if (tortuga.getPosicion() == 70) {
            System.out.println("--- La tortuga gana ---");
        } else {
            System.out.println("--- La liebre gana ---");
        }
    }
}

