package Unidad_3_Graficacion_3D.src;

import javax.swing.*;
import java.awt.*;

public class Ejercicio1 extends JPanel {
    // 1. Lista de 8 vértices (x, y, z) centrados en el origen
    double[][] vertices = {
        {-50, -50, -50}, { 50, -50, -50}, { 50,  50, -50}, {-50,  50, -50}, // Cara trasera (0-3)
        {-50, -50,  50}, { 50, -50,  50}, { 50,  50,  50}, {-50,  50,  50}  // Cara frontal (4-7)
    };

    // 2. Tabla de conectividad (12 aristas que unen índices de vértices)
    int[][] aristas = {
        {0,1}, {1,2}, {2,3}, {3,0}, // Cara trasera
        {4,5}, {5,6}, {6,7}, {7,4}, // Cara frontal
        {0,4}, {1,5}, {2,6}, {3,7}  // Conectores de profundidad
    };

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        int cx = getWidth() / 2;
        int cy = getHeight() / 2;

        // Proyectar cada vértice 3D a 2D (Proyección Caballera simple)
        int[][] puntos2D = new int[vertices.length][2];
        for (int i = 0; i < vertices.length; i++) {
            double x = vertices[i][0];
            double y = vertices[i][1];
            double z = vertices[i][2];
            puntos2D[i][0] = (int) (cx + x + z * 0.4);
            puntos2D[i][1] = (int) (cy - y - z * 0.4); // Se resta Y porque en pantalla Y crece hacia abajo
        }

        // Dibujar aristas conectando los puntos proyectados
        g.setColor(new Color(41, 128, 185));
        for (int[] arista : aristas) {
            int p1 = arista[0];
            int p2 = arista[1];
            g.drawLine(puntos2D[p1][0], puntos2D[p1][1], puntos2D[p2][0], puntos2D[p2][1]);
        }

        // Dibujar nodos de vértices
        g.setColor(Color.RED);
        for (int[] p : puntos2D) {
            g.fillOval(p[0] - 3, p[1] - 3, 6, 6);
        }
    }

    public static void main(String[] args) {
        JFrame f = new JFrame("Representación 3D - Wireframe Básico");
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.add(new Ejercicio1());
        f.setSize(450, 400);
        f.setLocationRelativeTo(null);
        f.setVisible(true);
    }
}