package it.unibo.mvc;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.GridLayout;
import java.awt.Toolkit;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.WindowConstants;

/**
 * A very simple program using a graphical interface.
 *
 */
public final class SimpleGUI {
    private static final int PROPORTION = 5;
    private final JFrame frame;
    private final Controller controller;

    SimpleGUI() {
        this.frame = new JFrame("A very simple program");
        this.controller = new SimpleController();
        final JPanel canvas = new JPanel(new BorderLayout());
        final JTextField textField = new JTextField();
        canvas.add(textField, BorderLayout.NORTH);
        final JTextArea textArea = new JTextArea();
        textArea.setEditable(false);
        final JScrollPane scrollPane = new JScrollPane(textArea);
        canvas.add(scrollPane, BorderLayout.CENTER);
        final JPanel secondCanvas = new JPanel(new GridLayout(1, 2));
        final JButton print = new JButton("Print");
        print.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(final ActionEvent ignored) {
                final String text = textField.getText();
                if (text.isBlank()) {
                    JOptionPane.showMessageDialog(SimpleGUI.this.frame, "Please enter some text before printing.",
                            "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                try {
                    SimpleGUI.this.controller.setNextStringToPrint(text);
                    SimpleGUI.this.controller.printNextString();
                    textField.setText("");
                } catch (final IllegalStateException e) {
                    JOptionPane.showMessageDialog(SimpleGUI.this.frame, "An error has occurred: " + e.getMessage(),
                            "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });
        secondCanvas.add(print);
        final JButton showHistory = new JButton("Show history");
        showHistory.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(final ActionEvent ignored) {
                textArea.setText("");
                final List<String> printHistory = SimpleGUI.this.controller.getPrintedStringsHistory();
                for (final String printedString : printHistory) {
                    textArea.append(printedString);
                    textArea.append("\n");
                }
                textArea.setCaretPosition(0);
            }
        });
        secondCanvas.add(showHistory);
        canvas.add(secondCanvas, BorderLayout.SOUTH);
        this.frame.setContentPane(canvas);
        this.frame.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
    }

    void display() {
        final Dimension screen = Toolkit.getDefaultToolkit().getScreenSize();
        final int sw = (int) screen.getWidth();
        final int sh = (int) screen.getHeight();
        this.frame.setSize(sw / PROPORTION, sh / PROPORTION);
        this.frame.setLocationByPlatform(true);
        this.frame.setVisible(true);
    }

    static void main() {
        new SimpleGUI().display();
    }
}
