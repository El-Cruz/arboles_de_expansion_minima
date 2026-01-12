package vista;

import modelo.Grafo;
import javax.swing.*;
import java.awt.*;

public class VentanaResultados extends JFrame {

    public VentanaResultados(Grafo grafoResultado, String algoritmo) {
        super("Resultado Final - " + algoritmo);
        setSize(800, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());


        PanelGrafo panel = new PanelGrafo(grafoResultado);
        add(panel, BorderLayout.CENTER);


        JLabel lblInfo = new JLabel("Costo Total del Árbol: " + calcularCosto(grafoResultado));
        lblInfo.setFont(new Font("Arial", Font.BOLD, 16));
        lblInfo.setHorizontalAlignment(SwingConstants.CENTER);
        lblInfo.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));
        add(lblInfo, BorderLayout.SOUTH);
    }

    private int calcularCosto(Grafo g) {
        return g.getAristas().stream().mapToInt(a -> a.getPeso()).sum();
    }
}