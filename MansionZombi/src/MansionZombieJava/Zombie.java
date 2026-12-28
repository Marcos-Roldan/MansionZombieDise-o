package MansionZombieJava;

public class Zombie {
    
    private int vidaActual;
    private int puntosAtaque;

    public Zombie(int numeroHabitacion) {
        int base = Dado.aleatorioCeroA(2) + 2 + (numeroHabitacion - 1);
        this.vidaActual = base;
        this.puntosAtaque = base;
    }

    public int getVidaActual() {
        return vidaActual;
    }

    public int getPuntosAtaque() {
        return puntosAtaque;
    }

    public boolean estaVivo() {
        return vidaActual > 0;
    }

    public int atacar() {
        return Dado.lanzar(puntosAtaque);
    }

    public void recibirDano(int cantidad) {
        vidaActual = vidaActual - cantidad;
        if (vidaActual < 0) {
            vidaActual = 0;
        }
    }
}