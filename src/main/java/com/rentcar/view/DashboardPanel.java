package com.rentcar.view;

import com.rentcar.dao.*;
import com.rentcar.util.Ui;
import javax.swing.*;
import java.awt.*;

/** View dashboard: membaca ringkasan melalui DAO, tanpa SQL di package view. */
public class DashboardPanel extends JPanel {
    private final JLabel vehicles=new JLabel("0"), customers=new JLabel("0"), rentals=new JLabel("0"), active=new JLabel("0");
    private final VehicleDao vehicleDao=new VehicleDao(); private final CustomerDao customerDao=new CustomerDao(); private final RentalDao rentalDao=new RentalDao();
    public DashboardPanel() { super(new BorderLayout(15,15)); setBackground(Ui.BG); setBorder(BorderFactory.createEmptyBorder(22,22,22,22)); JLabel h=new JLabel("Dashboard"); h.setFont(new Font("Arial",Font.BOLD,24)); add(h,BorderLayout.NORTH); JPanel cards=new JPanel(new GridLayout(2,2,16,16)); cards.setOpaque(false); cards.add(card("TOTAL KENDARAAN",vehicles)); cards.add(card("TOTAL PELANGGAN",customers)); cards.add(card("TOTAL PENYEWAAN",rentals)); cards.add(card("SEDANG DISEWA",active)); add(cards); JButton b=Ui.button("Perbarui Data"); b.addActionListener(e->load()); add(b,BorderLayout.SOUTH); load(); }
    private JPanel card(String title,JLabel value) { JPanel p=new JPanel(new BorderLayout(5,10)); p.setBackground(Color.WHITE); p.setBorder(BorderFactory.createEmptyBorder(20,22,20,22)); p.add(new JLabel(title),BorderLayout.NORTH); value.setFont(new Font("Arial",Font.BOLD,34)); value.setForeground(Ui.BLUE); p.add(value); return p; }
    private void load() { try { vehicles.setText(String.valueOf(vehicleDao.count())); customers.setText(String.valueOf(customerDao.count())); rentals.setText(String.valueOf(rentalDao.count())); active.setText(String.valueOf(rentalDao.countActive())); } catch(Exception e) { Ui.error(this,e); } }
}
