package controlador;

import modelo.Arista;
import modelo.Grafo;
import modelo.Nodo;
import vista.VentanaPrincipal;
import vista.VentanaResultados;

import javax.swing.*;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Controlador {
    private VentanaPrincipal vista;
    private Grafo grafo;

    public Controlador(VentanaPrincipal vista, Grafo grafo) {
        this.vista = vista;
        this.grafo = grafo;
        initController();
    }

    private void initController(){
        vista.getBtnGenerar().addActionListener(e -> {
            Grafo nuevoGrafo = new Grafo();
            this.grafo = nuevoGrafo;
            vista.setGrafo(nuevoGrafo);
            vista.setEstadoTexto("Nuevo grafo aleatorio generado.");
        });

        // Botón: Algoritmo Kruskal
        vista.getBtnKruskal().addActionListener(e -> {
            bloquearBotones(true);
            new Thread(this::ejecutarKruskal).start();
        });

        // Botón: Algoritmo Prim
        vista.getBtnPrim().addActionListener(e -> {
            bloquearBotones(true);
            new Thread(this::ejecutarPrim).start();
        });
    }

    private void ejecutarKruskal() {
        grafo.reiniciarEstados();
        vista.setEstadoTexto("Iniciando Kruskal... Ordenando aristas.");
        vista.getPanelGrafo().repaint();

        // 1. Obtener y ordenar aristas por peso
        List<Arista> aristasOrdenadas = new ArrayList<>(grafo.getAristas());
        Collections.sort(aristasOrdenadas);

        // 2. Estructura Union-Find para detectar ciclos
        int numNodos = grafo.getNodos().size();
        int[] padre = new int[numNodos];
        for (int i = 0; i < numNodos; i++) padre[i] = i; // Cada nodo es su propio padre al inicio

        int aristasMST = 0;

        try {
            for (Arista arista : aristasOrdenadas) {
                // Si ya tenemos V-1 aristas, terminamos
                if (aristasMST >= numNodos - 1) break;

                // Animación: Marcar como CANDIDATA (Rojo)
                arista.setEstado(Arista.Estado.CANDIDATA);
                //vista.setEstadoTexto("Evaluando arista de peso " + arista.getPeso() + "...");
                vista.getPanelGrafo().repaint();
                Thread.sleep(800);

                // Lógica de Union-Find
                int raizOrigen = find(padre, obtenerIndice(arista.getOrigen()));
                int raizDestino = find(padre, obtenerIndice(arista.getDestino()));

                if (raizOrigen != raizDestino) {
                    // No forman ciclo -> ACEPTAR
                    arista.setEstado(Arista.Estado.SELECCIONADA_MST);
                    union(padre, raizOrigen, raizDestino);
                    aristasMST++;
                    //vista.setEstadoTexto("¡Aceptada! No forma ciclo.");
                } else {
                    // Forman ciclo -> RECHAZAR (Volver a Gris)
                    arista.setEstado(Arista.Estado.NORMAL);
                    vista.setEstadoTexto("Rechazada. Formaría un ciclo.");
                }

                vista.getPanelGrafo().repaint();
                Thread.sleep(800);
            }
            vista.setEstadoTexto("Kruskal finalizado. MST completado.");
            mostrarResultadoEnNuevaVentana("Algoritmo de Kruskal");
        } catch (InterruptedException e) {
            e.printStackTrace();
        } finally {
            bloquearBotones(false);
        }
    }

    // Métodos auxiliares para Union-Find
    private int obtenerIndice(Nodo n) {
        return grafo.getNodos().indexOf(n);
    }

    private int find(int[] padre, int i) {
        if (padre[i] == i) return i;
        return find(padre, padre[i]);
    }

    private void union(int[] padre, int x, int y) {
        int raizX = find(padre, x);
        int raizY = find(padre, y);
        padre[raizX] = raizY;
    }

    // --- ALGORITMO DE PRIM ---
    private void ejecutarPrim() {
        grafo.reiniciarEstados();

        // Obtener nodo inicial del JComboBox
        String nombreInicio = (String) vista.getComboNodos().getSelectedItem();
        Nodo nodoInicial = grafo.getNodos().stream()
                .filter(n -> n.getNombre().equals(nombreInicio))
                .findFirst().orElse(grafo.getNodos().get(0));

        //vista.setEstadoTexto("Iniciando Prim desde el nodo " + nodoInicial.getNombre());

        // Estructuras para Prim
        List<Nodo> visitados = new ArrayList<>();
        visitados.add(nodoInicial);
        nodoInicial.setVisitado(true);
        vista.getPanelGrafo().repaint();

        int numNodos = grafo.getNodos().size();

        try {
            // El bucle corre hasta que todos los nodos estén en el MST
            while (visitados.size() < numNodos) {
                Thread.sleep(800);

                Arista mejorArista = null;
                int menorPeso = Integer.MAX_VALUE;

                // Buscar la arista más pequeña que conecte un nodo VISITADO con uno NO VISITADO
                for (Arista a : grafo.getAristas()) {
                    boolean origenVisitado = visitados.contains(a.getOrigen());
                    boolean destinoVisitado = visitados.contains(a.getDestino());

                    // Animacion
                    if (origenVisitado ^ destinoVisitado) {

                        if (a.getPeso() < menorPeso) {
                            menorPeso = a.getPeso();
                            mejorArista = a;
                        }
                    }
                }

                if (mejorArista != null) {
                    // Animación: Marcar la ganadora como candidata un momento
                    mejorArista.setEstado(Arista.Estado.CANDIDATA);
                    //vista.setEstadoTexto("Seleccionando conexión más barata: Peso " + menorPeso);
                    vista.getPanelGrafo().repaint();
                    Thread.sleep(800);

                    // Confirmar selección
                    mejorArista.setEstado(Arista.Estado.SELECCIONADA_MST);

                    // Marcar el nuevo nodo como visitado
                    Nodo nuevoNodo = visitados.contains(mejorArista.getOrigen()) ?
                            mejorArista.getDestino() : mejorArista.getOrigen();

                    nuevoNodo.setVisitado(true);
                    visitados.add(nuevoNodo);

                    //vista.setEstadoTexto("Agregado nodo " + nuevoNodo.getNombre() + " al árbol.");
                    vista.getPanelGrafo().repaint();
                } else {
                    vista.setEstadoTexto("Error: El grafo no es conexo.");
                    break;
                }
            }
            vista.setEstadoTexto("Prim finalizado. Todos los nodos conectados.");
            mostrarResultadoEnNuevaVentana("Algoritmo de Prim");
        } catch (InterruptedException e) {
            e.printStackTrace();
        } finally {
            bloquearBotones(false);
        }
    }

    private void bloquearBotones(boolean bloquear) {
        vista.getBtnGenerar().setEnabled(!bloquear);
        vista.getBtnKruskal().setEnabled(!bloquear);
        vista.getBtnPrim().setEnabled(!bloquear);
    }

    // Metodo  para abrir la ventana de resultados
    private void mostrarResultadoEnNuevaVentana(String nombreAlgoritmo) {
        // 1. Filtrar solo las aristas que son parte del MST
        List<Arista> aristasMST = new ArrayList<>();
        for (Arista a : grafo.getAristas()) {
            if (a.getEstado() == Arista.Estado.SELECCIONADA_MST) {
                // Creamos una COPIA de la arista para el nuevo grafo
                // para que no se afecte si reiniciamos el grafo principal
                Arista copia = new Arista(a.getOrigen(), a.getDestino(), a.getPeso());
                copia.setEstado(Arista.Estado.SELECCIONADA_MST);
                aristasMST.add(copia);
            }
        }

        // 2. Crear el nuevo grafo "limpio"
        // Usamos los mismos nodos (misma posición) pero solo las aristas filtradas
        Grafo grafoFinal = new Grafo(grafo.getNodos(), aristasMST);

        // 3. Abrir la ventana en el hilo de la interfaz (Swing)
        SwingUtilities.invokeLater(() -> {
            new VentanaResultados(grafoFinal, nombreAlgoritmo).setVisible(true);
        });
    }
}
