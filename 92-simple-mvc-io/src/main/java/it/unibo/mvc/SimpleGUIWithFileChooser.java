package it.unibo.mvc;

import java.awt.BorderLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFileChooser;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;

/**
 * A very simple program using a graphical interface.
 *
 */
public final class SimpleGUIWithFileChooser {
    private final SimpleGUI view;

    SimpleGUIWithFileChooser() {
        this.view = new SimpleGUI();
        final JPanel secondCanvas = new JPanel(new BorderLayout());
        final JTextField textField = new JTextField(this.view.getController().getCurrentFilePath());
        textField.setEditable(false);
        secondCanvas.add(textField, BorderLayout.CENTER);
        final JButton browseButton = new JButton("Browse...");
        browseButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(final ActionEvent ignored) {
                final JFileChooser fileChooser = new JFileChooser(
                        SimpleGUIWithFileChooser.this.view.getController().getCurrentFile());
                final int returnState = fileChooser.showSaveDialog(SimpleGUIWithFileChooser.this.view.getJFrame());
                if (returnState == JFileChooser.APPROVE_OPTION) {
                    SimpleGUIWithFileChooser.this.view.getController().setCurrentFile(fileChooser.getSelectedFile());
                    textField.setText(SimpleGUIWithFileChooser.this.view.getController().getCurrentFilePath());
                } else if (returnState != JFileChooser.CANCEL_OPTION) {
                    JOptionPane.showMessageDialog(SimpleGUIWithFileChooser.this.view.getJFrame(),
                            "An error has occurred!", "Error: ", JOptionPane.ERROR_MESSAGE);
                }
            }
        });
        secondCanvas.add(browseButton, BorderLayout.LINE_END);
        this.view.getJFrame().getContentPane().add(secondCanvas, BorderLayout.NORTH);
    }

    void display() {
        this.view.display();
    }

    static void main() {
        new SimpleGUIWithFileChooser().display();
    }
}
