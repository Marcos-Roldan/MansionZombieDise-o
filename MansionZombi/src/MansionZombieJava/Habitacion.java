package MansionZombieJava;

public class Habitacion {
    
    private final int numero;
    private int zombiesActivos = 1;
    private int intentosBusqueda = 3;

    public Habitacion(int numero) {
        this.numero = numero;
    }

    public int getNumero() { 
        return numero; 
    }
    public int getZombiesActivos() { 
        return zombiesActivos; 
    }
    public int getIntentosBusqueda() { 
        return intentosBusqueda; 
    }

    public void agregarZombies(int cantidad) {
        zombiesActivos = zombiesActivos + cantidad;
    }

    public void reducirZombie() {
        if (zombiesActivos > 0) {
            zombiesActivos--;
        }
    }

    public void reducirIntentos() {
        if (intentosBusqueda > 0) {
            intentosBusqueda--;
        }
    }
}
