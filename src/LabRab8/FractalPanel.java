package LabRab8;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import javax.swing.JPanel;

public class FractalPanel extends JPanel {

    // 1024 = 2 в степени 10. Катет делится пополам без округления 10 раз
    private static final int SIDE = 1024;
    private int depth;

    public FractalPanel(int depth) {
        this.depth = depth;
        setBackground(Color.WHITE);
        setPreferredSize(new Dimension(660, 590));
    }

    public void setDepth(int depth) {
        this.depth = depth;
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        // Вписываем квадрат с рисунком в окно с отступом 24 пикселя
        int pixels = getWidth();
        if (getHeight() < pixels) {
            pixels = getHeight();
        }
        pixels -= 48;
        if (pixels <= 0) {
            return;
        }

        Graphics2D pen = (Graphics2D) g.create();
        pen.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        pen.setColor(Color.BLACK);
        pen.translate((getWidth() - pixels) / 2, (getHeight() - pixels) / 2);

        // Считаем координаты в квадрате 1024 x 1024 при любом размере окна
        double scale = (double) pixels / SIDE;
        pen.scale(scale, scale);
        pen.setStroke(new BasicStroke((float) (1.3 / scale)));

        Fractal.draw(pen, 0, SIDE, SIDE, depth);
        pen.dispose();
    }
}
