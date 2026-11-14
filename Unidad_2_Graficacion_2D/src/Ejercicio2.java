package Unidad_2_Graficacion_2D.src;

import javax.swing.*;
import java.awt.*;

public class Ejercicio2 extends JPanel {
    int[] xOrig = {80, 140, 140, 80};
    int[] yOrig = {80, 80, 140, 140};
    double sx = 1.8, sy = 1.8;

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        // Original
        g.setColor(Color.BLACK);
        g.drawPolygon(xOrig, yOrig, 4);
        g.drawString("Original", 80, 75);

        // Escalamiento respecto al origen (0,0) -> Se aleja del origen
        int[] xOrigen = new int[4];
        int[] yOrigen = new int[4];
        for (int i = 0; i < 4; i++) {
            xOrigen[i] = (int) (xOrig[i] * sx);
            yOrigen[i] = (int) (yOrig[i] * sy);
        }
        g.setColor(Color.RED);
        g.drawPolygon(xOrigen, yOrigen, 4);
        g.drawString("Respecto a (0,0)", xOrigen[0], yOrigen[0] - 5);

        // Escalamiento respecto al centroide (xf=110, yf=110) -> Se mantiene en su sitio
        int xf = 110, yf = 110;
        int[] xFijo = new int[4];
        int[] yFijo = new int[4];
        for (int i = 0; i < 4; i++) {
            xFijo[i] = (int) (xf + (xOrig[i] - xf) * sx);
            yFijo[i] = (int) (yf + (yOrig[i] - yf) * sy);
        }
        g.setColor(new Color(39, 174, 96));
        g.drawPolygon(xFijo, yFijo, 4);
        g.drawString("Respecto al centro", xFijo[0], yFijo[2] + 15);
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Escalamiento - Nivel Básico");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.add(new Ejercicio2());
        frame.setSize(450, 400);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}
