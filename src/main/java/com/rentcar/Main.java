package com.rentcar;

import com.rentcar.view.LoginFrame;
import javax.swing.*;

/** Entry point aplikasi Swing. */
public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try { UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName()); } catch (Exception ignored) { }
            new LoginFrame().setVisible(true);
        });
    }
}
