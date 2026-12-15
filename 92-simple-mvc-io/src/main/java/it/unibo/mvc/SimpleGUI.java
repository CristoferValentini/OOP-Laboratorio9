package it.unibo.mvc;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.Toolkit;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.IOException;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextArea;

/**
 * A very simple program using a graphical interface.
 *
 */
public final class SimpleGUI {
    private static final int PROPORTION = 5;
    private static final String TITLE = "My first Java graphical interface";
    private final JFrame frame;
    private final Controller controller;

    SimpleGUI() {
        this.frame = new JFrame(TITLE);
        this.controller = new Controller();
        final JPanel canvas = new JPanel(new BorderLayout());
        final JTextArea textArea = new JTextArea();
        canvas.add(textArea, BorderLayout.CENTER);
        final JButton saveButton = new JButton("Save");
        saveButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(final ActionEvent ignored) {
                try {
                    SimpleGUI.this.controller.writeOnCurrentFile(textArea.getText());
                } catch (final IOException e) {
                    JOptionPane.showMessageDialog(SimpleGUI.this.frame,
                            "An error has occurred: " + e.getMessage(), "Error: ", JOptionPane.ERROR_MESSAGE);
                }
            }
        });
        canvas.add(saveButton, BorderLayout.SOUTH);
        this.frame.setContentPane(canvas);
        this.frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    void display() {
        final Dimension screen = Toolkit.getDefaultToolkit().getScreenSize();
        final int sw = (int) screen.getWidth();
        final int sh = (int) screen.getHeight();
        this.frame.setSize(sw / PROPORTION, sh / PROPORTION);
        this.frame.setLocationByPlatform(true);
        this.frame.setVisible(true);
    }

    JFrame getJFrame() {
        return this.frame;
    }

    Controller getController() {
        return this.controller;
    }

    static void main() {
        new SimpleGUI().display();
    }
}
