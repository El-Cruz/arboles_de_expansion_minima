package modelo;

import java.awt.*;

public class Nodo {
    private String nombre;
    private Point posicion;
    private boolean visitado;

    public Nodo(String nombre, int x, int y) {
        this.nombre = nombre;
        this.posicion = new Point(x, y);
        this.visitado = false;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Point getPosicion() {
        return posicion;
    }

    public void setPosicion(Point posicion) {
        this.posicion = posicion;
    }

    public boolean isVisitado() {
        return visitado;
    }

    public void setVisitado(boolean visitado) {
        this.visitado = visitado;
    }
}
