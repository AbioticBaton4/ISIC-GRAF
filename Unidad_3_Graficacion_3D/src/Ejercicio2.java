package Unidad_3_Graficacion_3D.src;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.*;

public class Ejercicio2 extends JPanel implements MouseMotionListener {
    double[][] vertices = {
        {-70,-70,-70}, {70,-70,-70}, {70,70,-70}, {-70,70,-70},
        {-70,-70, 70}, {70,-70, 70}, {70,70, 70}, {-70,70, 70}
    };
    int[][] caras = {
        {0,1,2,3}, {4,5,6,7}, {0,1,5,4}, {2,3,7,6}, {0,3,7,4}, {1,2,6,5}
    };
    Color[] colores = {
        new Color(231,76,60), new Color(46,204,113), new Color(52,152,219),
        new Color(241,196,15), new Color(155,89,182), new Color(230,126,34)
    };
    double angX = 0.5, angY = 0.5;
    int prevX, prevY;

    public Ejercicio2() {
        addMouseMotionListener(this);
        addMouseListener(new MouseAdapter() {
            public void mousePressed(MouseEvent e) { prevX = e.getX(); prevY = e.getY(); }
        });
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        int cx = getWidth() / 2, cy = getHeight() / 2;

        // Transformar vértices
        double[][] rotados = new double[8][3];
        for (int i = 0; i < 8; i++) {
            double x = vertices[i][0], y = vertices[i][1], z = vertices[i][2];
            // Rotación Y
            double x1 = x * Math.cos(angY) - z * Math.sin(angY);
            double z1 = x * Math.sin(angY) + z * Math.cos(angY);
            // Rotación X
            double y2 = y * Math.cos(angX) - z1 * Math.sin(angX);
            double z2 = y * Math.sin(angX) + z1 * Math.cos(angX);
            rotados[i] = new double[]{x1, y2, z2};
        }

        // Ordenar caras por Z promedio (Algoritmo del Pintor: de más lejana a más cercana)
        Integer[] orden = {0, 1, 2, 3, 4, 5};
        Arrays.sort(orden, (a, b) -> {
            double zA = 0, zB = 0;
            for (int v : caras[a]) zA += rotados[v][2];
            for (int v : caras[b]) zB += rotados[v][2];
            return Double.compare(zA, zB);
        });

        for (int idx : orden) {
            Polygon poly = new Polygon();
            for (int v : caras[idx]) {
                double fov = 400.0 / (400.0 - rotados[v][2]);
                poly.addPoint((int)(cx + rotados[v][0] * fov), (int)(cy - rotados[v][1] * fov));
            }
            g2d.setColor(colores[idx]);
            g2d.fillPolygon(poly);
            g2d.setColor(Color.BLACK);
            g2d.drawPolygon(poly);
        }
        g2d.drawString("Arrastra el ratón para rotar el sólido 3D", 15, 25);
    }

    @Override
    public void mouseDragged(MouseEvent e) {
        angY += (e.getX() - prevX) * 0.01;
        angX += (e.getY() - prevY) * 0.01;
        prevX = e.getX(); prevY = e.getY();
        repaint();
    }
    @Override public void mouseMoved(MouseEvent e) {}

    public static void main(String[] args) {
        JFrame f = new JFrame("Visor 3D Sólido (Algoritmo del Pintor)");
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.add(new Ejercicio2());
        f.setSize(500, 450);
        f.setLocationRelativeTo(null);
        f.setVisible(true);
    }
}