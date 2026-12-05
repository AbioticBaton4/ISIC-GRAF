package Unidad_2_Graficacion_2D.src;

import javax.swing.*;
import java.awt.*;

public class Ejercicio11 extends JPanel {
    // 6 puntos de control (generarán 6 - 3 = 3 tramos suaves conectados)
    int[] px = {50, 110, 200, 300, 390, 450};
    int[] py = {240, 70, 230, 60,  220, 90};

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        // Dibujar polígono de control
        g.setColor(Color.LIGHT_GRAY);
        for (int i = 0; i < px.length - 1; i++) {
            g.drawLine(px[i], py[i], px[i + 1], py[i + 1]);
        }
        g.setColor(Color.DARK_GRAY);
        for (int i = 0; i < px.length; i++) {
            g.fillOval(px[i] - 4, py[i] - 4, 8, 8);
            g.drawString("P" + i, px[i] - 5, py[i] - 8);
        }

        // Evaluar cada tramo i usando ventanas de 4 puntos [i, i+1, i+2, i+3]
        Color[] coloresTramo = {Color.BLUE, new Color(39, 174, 96), new Color(230, 126, 34)};
        for (int i = 0; i <= px.length - 4; i++) {
            g.setColor(coloresTramo[i % coloresTramo.length]);
            int prevX = -1, prevY = -1;

            for (double t = 0; t <= 1.001; t += 0.02) {
                double b0 = Math.pow(1 - t, 3) / 6.0;
                double b1 = (3 * Math.pow(t, 3) - 6 * t * t + 4) / 6.0;
                double b2 = (-3 * Math.pow(t, 3) + 3 * t * t + 3 * t + 1) / 6.0;
                double b3 = Math.pow(t, 3) / 6.0;

                int x = (int) Math.round(b0 * px[i] + b1 * px[i+1] + b2 * px[i+2] + b3 * px[i+3]);
                int y = (int) Math.round(b0 * py[i] + b1 * py[i+1] + b2 * py[i+2] + b3 * py[i+3]);

                if (prevX != -1) g.drawLine(prevX, prevY, x, y);
                prevX = x;
                prevY = y;
            }
        }
        g.setColor(Color.BLACK);
        g.drawString("Cada color es un tramo B-Spline con continuidad C2 entre uniones", 20, 25);
    }

    public static void main(String[] args) {
        JFrame f = new JFrame("Curva B-Spline Cúbica - Básico");
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.add(new Ejercicio11());
        f.setSize(520, 330);
        f.setLocationRelativeTo(null);
        f.setVisible(true);
    }
}
