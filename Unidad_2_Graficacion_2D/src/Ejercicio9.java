package Unidad_2_Graficacion_2D.src;

import javax.swing.*;
import java.awt.*;

public class Ejercicio9 extends JPanel {
    // 4 Puntos de control: P0 (inicio), P1 y P2 (control), P3 (fin)
    int[] px = {60, 100, 340, 380};
    int[] py = {250, 40,  40,  250};

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        // 1. Dibujar polígono de control (líneas guía) y puntos
        g.setColor(Color.LIGHT_GRAY);
        for (int i = 0; i < 3; i++) {
            g.drawLine(px[i], py[i], px[i + 1], py[i + 1]);
        }
        g.setColor(Color.RED);
        for (int i = 0; i < 4; i++) {
            g.fillOval(px[i] - 4, py[i] - 4, 8, 8);
            g.drawString("P" + i, px[i] + 6, py[i] - 4);
        }

        // 2. Calcular y dibujar la curva de Bézier paso a paso (t de 0.0 a 1.0)
        g.setColor(new Color(41, 128, 185));
        int prevX = px[0], prevY = py[0];

        for (double t = 0.01; t <= 1.001; t += 0.01) {
            double u = 1 - t;
            // Polinomios de Bernstein de grado 3
            double b0 = u * u * u;
            double b1 = 3 * u * u * t;
            double b2 = 3 * u * t * t;
            double b3 = t * t * t;

            int x = (int) Math.round(b0 * px[0] + b1 * px[1] + b2 * px[2] + b3 * px[3]);
            int y = (int) Math.round(b0 * py[0] + b1 * py[1] + b2 * py[2] + b3 * py[3]);

            g.drawLine(prevX, prevY, x, y);
            prevX = x;
            prevY = y;
        }
    }

    public static void main(String[] args) {
        JFrame f = new JFrame("Curva de Bézier Cúbica - Básico");
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.add(new Ejercicio9());
        f.setSize(460, 340);
        f.setLocationRelativeTo(null);
        f.setVisible(true);
    }
}
