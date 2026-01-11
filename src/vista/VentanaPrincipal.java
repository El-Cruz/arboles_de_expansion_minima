package vista;

import modelo.*;

import javax.swing.*;
import java.awt.*;
import java.util.*;
import java.util.List;

public class VentanaPrincipal extends JFrame {
    private PanelGrafo panelGrafo;
    private Grafo grafo;

    // Controles
    private JButton btnGenerar;
    private JButton btnKruskal;
    private JButton btnPrim;
    private JComboBox<String> comboNodos;
    private JLabel lblEstado;

    public VentanaPrincipal(){
        super("Simulador de Árboles de Expansión Mínima (MST)");
        setSize(900, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // 1. Inicializar Grafo y Panel
        grafo = new Grafo();
        panelGrafo = new PanelGrafo(grafo);
        add(panelGrafo, BorderLayout.CENTER);

        // 2. Panel de Controles (Abajo)
        JPanel panelControles = new JPanel();
        panelControles.setBackground(Color.WHITE);
        panelControles.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        btnGenerar = new JButton("Nuevo Grafo");
        btnKruskal = new JButton("Ejecutar Kruskal");
        btnPrim = new JButton("Ejecutar Prim");

        JLabel lblInicio = new JLabel("Inicio (Prim):");
        comboNodos = new JComboBox<>();
        actualizarComboNodos(); // Llenar con A, B, C...

        // Estilizar botón importante
        btnGenerar.setBackground(new Color(70, 130, 180));
        btnGenerar.setForeground(Color.WHITE);

        panelControles.add(btnGenerar);
        panelControles.add(Box.createHorizontalStrut(20)); // Espacio
        panelControles.add(btnKruskal);
        panelControles.add(Box.createHorizontalStrut(20));
        panelControles.add(lblInicio);
        panelControles.add(comboNodos);
        panelControles.add(btnPrim);

        // 3. Barra de Estado (Arriba)
        lblEstado = new JLabel("Listo. Seleccione un algoritmo.");
        lblEstado.setFont(new Font("Consolas", Font.BOLD, 14));
        lblEstado.setHorizontalAlignment(SwingConstants.CENTER);
        lblEstado.setBorder(BorderFactory.createEmptyBorder(5,0,5,0));

        add(lblEstado, BorderLayout.NORTH);
        add(panelControles, BorderLayout.SOUTH);
    }

    public void actualizarComboNodos() {
        comboNodos.removeAllItems();
        List<Nodo> lista = grafo.getNodos();
        for (Nodo n : lista) {
            comboNodos.addItem(n.getNombre());
        }
    }

    public Grafo getGrafo() { return grafo; }

    public void setGrafo(Grafo nuevoGrafo) {
        this.grafo = nuevoGrafo;
        panelGrafo.setGrafo(nuevoGrafo);
        actualizarComboNodos();
    }

    public PanelGrafo getPanelGrafo() { return panelGrafo; }
    public JButton getBtnGenerar() { return btnGenerar; }
    public JButton getBtnKruskal() { return btnKruskal; }
    public JButton getBtnPrim() { return btnPrim; }
    public JComboBox<String> getComboNodos() { return comboNodos; }

    public void setEstadoTexto(String texto) {
        lblEstado.setText(texto);
    }
}
