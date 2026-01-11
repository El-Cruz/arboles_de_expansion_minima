package modelo;

public class Arista implements Comparable<Arista>{
    private Nodo origen;
    private Nodo destino;
    private int peso;

    public enum Estado {NORMAL, CANDIDATA, SELECCIONADA_MST}
    private Estado estado;

    public Arista(Nodo origen, Nodo destino, int peso){
        this.origen = origen;
        this.destino = destino;
        this.peso = peso;
        this.estado = Estado.NORMAL;
    }

    @Override
    public int compareTo(Arista otra) {
        return Integer.compare(this.peso, otra.peso);
    }

    public Nodo getOrigen() {
        return origen;
    }

    public void setOrigen(Nodo origen) {
        this.origen = origen;
    }

    public Nodo getDestino() {
        return destino;
    }

    public void setDestino(Nodo destino) {
        this.destino = destino;
    }

    public int getPeso() {
        return peso;
    }

    public void setPeso(int peso) {
        this.peso = peso;
    }

    public Estado getEstado() {
        return estado;
    }

    public void setEstado(Estado estado) {
        this.estado = estado;
    }
}
