import controlador.Controlador;
import modelo.Grafo;
import vista.VentanaPrincipal;

import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            VentanaPrincipal ventana = new VentanaPrincipal();
            Grafo grafo = ventana.getGrafo();
            new Controlador(ventana, grafo);
            ventana.setVisible(true);
        });
    }
}
