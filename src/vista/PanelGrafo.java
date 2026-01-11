package vista;

import modelo.*;

import javax.swing.*;
import java.awt.*;

public class PanelGrafo extends JPanel {
    private Grafo grafo;

    public PanelGrafo(Grafo grafo){
        this.grafo = grafo;
        this.setBackground(new Color(240, 240, 240));
    }

    public void setGrafo(Grafo grafo){
        this.grafo = grafo;
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;

        // Activar suavizado
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        if (grafo == null) return;

        // 1. DIBUJAR ARISTAS

        for (Arista arista : grafo.getAristas()) {
            Point p1 = arista.getOrigen().getPosicion();
            Point p2 = arista.getDestino().getPosicion();

            // Configurar color y grosor según el estado
            switch (arista.getEstado()) {
                case SELECCIONADA_MST:
                    g2.setColor(new Color(34, 139, 34));
                    g2.setStroke(new BasicStroke(4));
                    break;
                case CANDIDATA:
                    g2.setColor(Color.RED);
                    g2.setStroke(new BasicStroke(3));
                    break;
                default: // NORMAL
                    g2.setColor(Color.GRAY);
                    g2.setStroke(new BasicStroke(1));
            }

            g2.drawLine(p1.x, p1.y, p2.x, p2.y);
            int midX = (p1.x + p2.x) / 2;
            int midY = (p1.y + p2.y) / 2;
            g2.setColor(Color.WHITE);
            g2.fillOval(midX - 10, midY - 10, 20, 20);
            g2.setColor(Color.BLACK);
            g2.setFont(new Font("Arial", Font.BOLD, 12));
            g2.drawString(String.valueOf(arista.getPeso()), midX - 4, midY + 5);
        }

        // 2. DIBUJAR NODOS (Círculos)
        for (Nodo nodo : grafo.getNodos()) {
            Point p = nodo.getPosicion();
            int radio = 20; // Tamaño del nodo

            // Color del nodo: Amarillo si es visitado , Azul si no
            if (nodo.isVisitado()) {
                g2.setColor(new Color(255, 215, 0));
            } else {
                g2.setColor(new Color(100, 149, 237));
            }

            g2.fillOval(p.x - radio, p.y - radio, radio * 2, radio * 2);
            g2.setColor(Color.BLACK);
            g2.setStroke(new BasicStroke(2));
            g2.drawOval(p.x - radio, p.y - radio, radio * 2, radio * 2);
            g2.setColor(Color.BLACK);
            g2.setFont(new Font("Arial", Font.BOLD, 14));
            g2.drawString(nodo.getNombre(), p.x - 5, p.y + 5);
        }
    }

}
