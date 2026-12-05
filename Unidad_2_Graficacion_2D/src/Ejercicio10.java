package Unidad_2_Graficacion_2D.src;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.geom.*;

public class Ejercicio10 extends JFrame {
    private Point2D.Double[] pts = {
        new Point2D.Double(80, 320), new Point2D.Double(140, 70),
        new Point2D.Double(460, 70), new Point2D.Double(520, 320)
    };
    private int seleccionado = -1;
    private double tDemo = 0.5;

    public Ejercicio10() {
        setTitle("Editor Bézier + Construcción de De Casteljau");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(640, 480);
        setLayout(new BorderLayout());

        JPanel lienzo = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

                // Polígono de control
                g2d.setColor(Color.LIGHT_GRAY);
                for (int i = 0; i < 3; i++)
                    g2d.draw(new Line2D.Double(pts[i], pts[i + 1]));

                // Curva Bézier nativa de Java2D
                CubicCurve2D curva = new CubicCurve2D.Double(
                    pts[0].x, pts[0].y, pts[1].x, pts[1].y,
                    pts[2].x, pts[2].y, pts[3].x, pts[3].y
                );
                g2d.setStroke(new BasicStroke(3f));
                g2d.setColor(new Color(41, 128, 185));
                g2d.draw(curva);

                // Visualización geométrica de De Casteljau en tDemo
                Point2D.Double q0 = lerp(pts[0], pts[1], tDemo);
                Point2D.Double q1 = lerp(pts[1], pts[2], tDemo);
                Point2D.Double q2 = lerp(pts[2], pts[3], tDemo);
                Point2D.Double r0 = lerp(q0, q1, tDemo);
                Point2D.Double r1 = lerp(q1, q2, tDemo);
                Point2D.Double puntoEnCurva = lerp(r0, r1, tDemo);

                g2d.setStroke(new BasicStroke(1.2f));
                g2d.setColor(new Color(39, 174, 96));
                g2d.draw(new Line2D.Double(q0, q1));
                g2d.draw(new Line2D.Double(q1, q2));
                g2d.setColor(new Color(230, 126, 34));
                g2d.draw(new Line2D.Double(r0, r1));
                g2d.fill(new Ellipse2D.Double(puntoEnCurva.x - 5, puntoEnCurva.y - 5, 10, 10));

                // Nodos arrastrables
                for (int i = 0; i < 4; i++) {
                    g2d.setColor(i == 0 || i == 3 ? Color.BLACK : Color.RED);
                    g2d.fill(new Ellipse2D.Double(pts[i].x - 6, pts[i].y - 6, 12, 12));
                    g2d.drawString("P" + i, (int) pts[i].x + 8, (int) pts[i].y - 6);
                }
                g2d.setColor(Color.DARK_GRAY);
                g2d.drawString("Arrastra cualquier punto rojo/negro con el ratón", 15, 25);
            }
        };

        lienzo.addMouseListener(new MouseAdapter() {
            public void mousePressed(MouseEvent e) {
                for (int i = 0; i < 4; i++) {
                    if (pts[i].distance(e.getPoint()) < 15) seleccionado = i;
                }
            }
            public void mouseReleased(MouseEvent e) { seleccionado = -1; }
        });

        lienzo.addMouseMotionListener(new MouseMotionAdapter() {
            public void mouseDragged(MouseEvent e) {
                if (seleccionado != -1) {
                    pts[seleccionado].setLocation(e.getPoint());
                    lienzo.repaint();
                }
            }
        });

        JSlider sliderT = new JSlider(0, 100, 50);
        sliderT.addChangeListener(e -> { tDemo = sliderT.getValue() / 100.0; lienzo.repaint(); });
        JPanel sur = new JPanel(new BorderLayout());
        sur.add(new JLabel(" Parámetro t (De Casteljau): "), BorderLayout.WEST);
        sur.add(sliderT, BorderLayout.CENTER);

        add(lienzo, BorderLayout.CENTER);
        add(sur, BorderLayout.SOUTH);
        setLocationRelativeTo(null);
    }

    private Point2D.Double lerp(Point2D.Double a, Point2D.Double b, double t) {
        return new Point2D.Double(a.x + (b.x - a.x) * t, a.y + (b.y - a.y) * t);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Ejercicio10().setVisible(true));
    }
}