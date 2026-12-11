package com.rentcar.view;

import com.rentcar.model.User;
import com.rentcar.util.Ui;
import javax.swing.*;
import java.awt.*;

/** Jendela utama dengan identitas akun aktif dan aksi logout. */
public class MainFrame extends JFrame {
    public MainFrame(User user) {
        setTitle("HotelStay - Manajemen Hotel");
        setSize(1150, 720);
        setMinimumSize(new Dimension(950, 600));
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel header = new JPanel(new BorderLayout(20, 0));
        header.setBackground(Ui.NAVY);
        header.setBorder(BorderFactory.createEmptyBorder(14, 24, 14, 20));
        JLabel title = new JLabel("HOTELSTAY  |  Sistem Manajemen Hotel");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Arial", Font.BOLD, 21));

        JPanel account = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        account.setOpaque(false);
        JLabel who = new JLabel("Login: " + user.nama() + "  |  Role: " + user.role());
        who.setForeground(new Color(225, 234, 247));
        JButton logout = Ui.button("Keluar Akun", Ui.RED);
        logout.setToolTipText("Keluar dari akun ini dan kembali ke halaman login");
        logout.addActionListener(e -> logout());
        account.add(who);
        account.add(logout);
        header.add(title, BorderLayout.WEST);
        header.add(account, BorderLayout.EAST);
        add(header, BorderLayout.NORTH);

        JTabbedPane tabs = new JTabbedPane();
        tabs.setToolTipText("Pilih menu untuk mengelola data hotel");
        tabs.addTab("Dashboard", new DashboardPanel());
        tabs.addTab("Kamar", new RoomPanel(user.isAdmin()));
        tabs.addTab("Tamu", new GuestPanel(user.isAdmin()));
        tabs.addTab("Reservasi", new ReservationPanel(user.isAdmin()));
        if (user.isAdmin()) tabs.addTab("User", new UserPanel());
        tabs.addTab("Riwayat", new HistoryPanel());
        add(tabs, BorderLayout.CENTER);

        JLabel footer = new JLabel("  Pilih menu di atas untuk memulai pekerjaan Anda");
        footer.setForeground(new Color(80, 90, 105));
        footer.setBorder(BorderFactory.createEmptyBorder(8, 12, 8, 12));
        add(footer, BorderLayout.SOUTH);
    }

    private void logout() {
        int answer = JOptionPane.showConfirmDialog(this,
                "Anda yakin ingin keluar dari akun ini?",
                "Konfirmasi Keluar",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE);
        if (answer == JOptionPane.YES_OPTION) {
            dispose();
            new LoginFrame().setVisible(true);
        }
    }
}
