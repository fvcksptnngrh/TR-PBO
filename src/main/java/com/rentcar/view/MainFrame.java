package com.rentcar.view;

import com.rentcar.util.Ui;
import javax.swing.*;
import java.awt.*;

/** Composition: frame menyusun seluruh view aplikasi dalam tab. */
public class MainFrame extends JFrame {
    public MainFrame() {
        setTitle("RentCar - Sistem Penyewaan Kendaraan"); setSize(1100,700); setMinimumSize(new Dimension(900,600)); setDefaultCloseOperation(EXIT_ON_CLOSE); setLocationRelativeTo(null); setLayout(new BorderLayout());
        JPanel header=new JPanel(new BorderLayout()); header.setBackground(Ui.NAVY); header.setBorder(BorderFactory.createEmptyBorder(18,25,18,25));
        JLabel title=new JLabel("RENTCAR  |  Sistem Penyewaan Kendaraan"); title.setForeground(Color.WHITE); title.setFont(new Font("Arial",Font.BOLD,21));
        JLabel sub=new JLabel("Aplikasi Desktop Java Swing + MySQL"); sub.setForeground(new Color(205,216,232)); JPanel labels=new JPanel(new GridLayout(2,1,0,4)); labels.setOpaque(false); labels.add(title); labels.add(sub); header.add(labels,BorderLayout.WEST); add(header,BorderLayout.NORTH);
        JTabbedPane tabs=new JTabbedPane(); tabs.addTab("Dashboard",new DashboardPanel()); tabs.addTab("Kendaraan",new VehiclePanel()); tabs.addTab("Pelanggan",new CustomerPanel()); tabs.addTab("Penyewaan",new RentalPanel()); tabs.addTab("Pengembalian",new ReturnPanel()); tabs.addTab("Riwayat",new HistoryPanel()); add(tabs,BorderLayout.CENTER);
        JLabel footer=new JLabel("  RENTCAR • Java OOP • JDBC • MySQL"); footer.setBorder(BorderFactory.createEmptyBorder(8,12,8,12)); add(footer,BorderLayout.SOUTH);
    }
}
