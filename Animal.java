package Principal;

public abstract class Animal implements Runnable {

    protected String nombre;
    protected int posicion = 1;
    protected final int META = 70;
    protected boolean terminado = false;

    // Variable compartida
    protected static boolean carreraTerminada = false;

    // Método sincronizado
    protected static synchronized boolean isCarreraTerminada() {
        return carreraTerminada;
    }

    protected static synchronized void setCarreraTerminada(boolean valor) {
        carreraTerminada = valor;
    }

    public Animal(String nombre) {
        this.nombre = nombre;
    }

    public int getPosicion() {
        return posicion;
    }

    public boolean haTerminado() {
        return terminado;
    }

    protected void avanzar(int cantidad) {
        posicion += cantidad;
        if (posicion < 1)
            posicion = 1;
        if (posicion >= META) {
            posicion = META;
            terminado = true;
        }
    }

    protected abstract void mover();

    @Override
    public void run() {
        System.out.println(nombre + " está en la línea de salida");

        while (!terminado && !isCarreraTerminada()) {
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {}

            // Comprobación inmediata
            if (isCarreraTerminada())
                break;

            mover();

            // Comprobación después de mover
            if (isCarreraTerminada())
                break;

            System.out.println(nombre + " → posición: " + posicion);

            if (terminado) {
                setCarreraTerminada(true);
            }
        }
    }
}
