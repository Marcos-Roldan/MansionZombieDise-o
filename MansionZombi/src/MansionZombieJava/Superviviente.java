package MansionZombieJava;

public class Superviviente {
    
    private int vidaActual = 20;
    private final int vidaMaxima = 20;
    private final int puntosAtaque = 4;
    private boolean tieneBotiquin = false;
    private int cantidadArmas = 0;
    private int cantidadProtecciones = 0;

    public int getVidaActual() { 
        return vidaActual; 
    }
    public int getPuntosAtaque() { 
        return puntosAtaque; 
    }
    public boolean isTieneBotiquin() { 
        return tieneBotiquin; 
    }
    public int getCantidadArmas() { 
        return cantidadArmas; 
    }
    public int getCantidadProtecciones() { 
        return cantidadProtecciones; 
    }

    public void setVidaActual(int vida) { 
        vidaActual = vida; 
    }
    public void setTieneBotiquin(boolean tiene) { 
        tieneBotiquin = tiene; 
    }
    public void setCantidadArmas(int armas) { 
        cantidadArmas = armas; 
    }
    public void setCantidadProtecciones(int protecciones) { 
        cantidadProtecciones = protecciones; 
    }

    public int atacar() {
        return Dado.lanzar(puntosAtaque) + cantidadArmas;
    }

    public void recibirDano(int dano) {
        int danoReal = Math.max(0, dano - cantidadProtecciones); //Se queda con el mas grande entre las dos
        vidaActual = Math.max(0, vidaActual - danoReal);//Lo mimso q ante spero restandoselo a la vida que tienes
    }

    public void curar() {
        if (tieneBotiquin) {
            vidaActual = Math.min(vidaMaxima, vidaActual + 4); //Se queda con el mas pequeño
            tieneBotiquin = false;
        }
    }
}
