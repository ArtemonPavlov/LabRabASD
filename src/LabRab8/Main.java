package LabRab8;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import javax.swing.BorderFactory;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JSlider;
import javax.swing.SwingUtilities;

public class Main {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(Main::openWindow);
    }

    private static void openWindow() {
        JFrame window = new JFrame("Лабораторная № 8. Рекурсия и фракталы");
        window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        window.setContentPane(createContent());
        window.setMinimumSize(new Dimension(440, 400));
        window.pack();
        window.setLocationRelativeTo(null);
        window.setVisible(true);
    }

    static JPanel createContent() {
        int startDepth = 2;
        FractalPanel drawing = new FractalPanel(startDepth);

        JLabel title = new JLabel("Глубина рекурсии");
        title.setFont(new Font("SansSerif", Font.BOLD, 16));
        JLabel value = new JLabel();
        value.setFont(new Font("SansSerif", Font.BOLD, 20));
        value.setForeground(new Color(23, 80, 148));

        JSlider slider = new JSlider(0, 10, startDepth);
        slider.setMajorTickSpacing(1);
        slider.setPaintTicks(true);
        slider.setPaintLabels(true);
        slider.setSnapToTicks(true);
        slider.setOpaque(false);

        // Каждое изменение ползунка задаёт новую глубину.
        value.setText("" + startDepth);
        slider.addChangeListener(event -> {
            int depth = slider.getValue();
            value.setText("" + depth);
            drawing.setDepth(depth);
        });

        JPanel controls = new JPanel(new BorderLayout(0, 6));
        controls.setBackground(new Color(240, 245, 251));
        controls.setBorder(BorderFactory.createEmptyBorder(10, 22, 10, 22));
        controls.add(title, BorderLayout.WEST);
        controls.add(value, BorderLayout.EAST);
        controls.add(slider, BorderLayout.SOUTH);

        JPanel content = new JPanel(new BorderLayout());
        content.add(drawing, BorderLayout.CENTER);
        content.add(controls, BorderLayout.SOUTH);
        return content;
    }
}
