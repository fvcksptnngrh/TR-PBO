package com.rentcar.view;

import com.rentcar.model.User;
import com.rentcar.service.AuthService;
import com.rentcar.util.Ui;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

/** Halaman login dengan bantuan akun awal dan pesan validasi yang jelas. */
public class LoginFrame extends JFrame {
    public LoginFrame() {
        setTitle("HotelStay - Masuk");
        setSize(460, 360);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel root = new JPanel(new BorderLayout(0, 14));
        root.setBackground(Ui.NAVY);
        root.setBorder(BorderFactory.createEmptyBorder(28, 38, 28, 38));
        JLabel title = new JLabel("HOTELSTAY", SwingConstants.CENTER);
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Arial", Font.BOLD, 29));
        JLabel subtitle = new JLabel("Silakan masuk untuk mengelola hotel", SwingConstants.CENTER);
        subtitle.setForeground(new Color(210, 220, 235));
        JPanel heading = new JPanel(new GridLayout(2, 1, 0, 4));
        heading.setOpaque(false);
        heading.add(title);
        heading.add(subtitle);
        root.add(heading, BorderLayout.NORTH);

        JTextField username = new JTextField();
        JPasswordField password = new JPasswordField();
        username.setToolTipText("Masukkan username Anda");
        password.setToolTipText("Masukkan password Anda");
        JPanel form = new JPanel(new GridLayout(0, 2, 10, 10));
        form.setOpaque(false);
        JLabel userLabel = new JLabel("Username");
        JLabel passLabel = new JLabel("Password");
        userLabel.setForeground(Color.WHITE);
        passLabel.setForeground(Color.WHITE);
        form.add(userLabel); form.add(username);
        form.add(passLabel); form.add(password);
        root.add(form, BorderLayout.CENTER);

        JButton masuk = Ui.button("Masuk ke Aplikasi", Ui.GREEN);
        masuk.setToolTipText("Masuk menggunakan akun yang terdaftar");
        getRootPane().setDefaultButton(masuk);
        JLabel hint = new JLabel("Akun awal: admin/admin123 atau user/user123", SwingConstants.CENTER);
        hint.setForeground(new Color(210, 220, 235));
        JPanel bottom = new JPanel(new BorderLayout(0, 8));
        bottom.setOpaque(false);
        bottom.add(masuk, BorderLayout.NORTH);
        bottom.add(hint, BorderLayout.SOUTH);
        root.add(bottom, BorderLayout.SOUTH);
        add(root);

        ActionListener login = e -> {
            if (username.getText().isBlank() || password.getPassword().length == 0) {
                Ui.errorMessage(this, "Username dan password wajib diisi.");
                return;
            }
            try {
                User user = new AuthService().login(username.getText().trim(), new String(password.getPassword()));
                dispose();
                new MainFrame(user).setVisible(true);
            } catch (Exception error) {
                Ui.error(this, error);
                password.setText("");
                password.requestFocusInWindow();
            }
        };
        masuk.addActionListener(login);
    }
}
