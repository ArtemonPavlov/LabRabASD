package LabRab8;

import java.awt.Graphics;

public class Fractal {

    // (x, y) — нижний левый угол, size — длина катета
    public static void draw(Graphics g, int x, int y, int size, int depth) {

        // Базовый случай, рисуем три стороны и завершаем этот вызов
        if (depth == 0) {
            g.drawLine(x, y, x, y - size);
            g.drawLine(x, y, x + size, y);
            g.drawLine(x, y - size, x + size, y);
            return;
        }

        int half = size / 2;

        // В Java координата y увеличивается вниз
        draw(g, x, y - half, half, depth - 1);  // Верхний левый
        draw(g, x, y, half, depth - 1);         // Нижний левый
        draw(g, x + half, y, half, depth - 1);  // Нижний правый
    }
}
