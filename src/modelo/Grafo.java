package modelo;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Grafo {
    private List<Nodo> nodos;
    private List<Arista> aristas;
    private final int MAX_NODOS = 5;

    public Grafo() {
        nodos = new ArrayList<>();
        aristas = new ArrayList<>();
        generarGrafoAleatorio();
    }

    public Grafo(List<Nodo> nodos, List<Arista> aristas) {
        this.nodos = nodos;
        this.aristas = aristas;
    }

    private void generarGrafoAleatorio(){
        Random random = new Random();
        int ancho = 700;
        int alto = 500;

        //Crear Nodos
        for (int i = 0 ; i < MAX_NODOS ; i++){
            int x = 50 + random.nextInt(ancho - 100);
            int y = 50 + random.nextInt(alto - 100);

            String nombre = String.valueOf((char)('A' + i));
            nodos.add(new Nodo(nombre, x, y));
        }
        //Crear Aristas
        for (int i = 0; i < MAX_NODOS - 1 ; i++){
            agregarAristaUnica(nodos.get(i), nodos.get(i+1), random.nextInt(20)+1);
        }
        //Agregamos aristas extra
        for (int i = 0; i < MAX_NODOS; i++) {
            Nodo n1 = nodos.get(i);
            Nodo n2 = nodos.get(random.nextInt(MAX_NODOS));

            if (n1 != n2) { // Evitar bucles sobre sí mismo
                agregarAristaUnica(n1, n2, random.nextInt(20) + 1);
            }
        }
    }

    private void agregarAristaUnica(Nodo n1, Nodo n2, int peso){
        for (Arista a : aristas){
            //Comprobar si tiene conexion
            if ((a.getOrigen() == n1 && a.getDestino() == n2) ||
                    (a.getOrigen() == n2 && a.getDestino() == n1)){
                return;
            }
        }
        aristas.add(new Arista(n1, n2, peso));
    }

    public void reiniciarEstados(){
        for (Nodo n : nodos) n.setVisitado(false);
        for (Arista a : aristas) a.setEstado(Arista.Estado.NORMAL);
    }

    public List<Nodo> getNodos() {
        return nodos;
    }

    public List<Arista> getAristas() {
        return aristas;
    }
}
