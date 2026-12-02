package com.rentcar.util;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.SQLIntegrityConstraintViolationException;

/** Encapsulation UI: warna, tabel, tombol, dan pesan error dipusatkan di satu utilitas. */
public final class Ui {
    public static final Color NAVY = new Color(20, 38, 68);
    public static final Color BLUE = new Color(42, 105, 190);
    public static final Color BG = new Color(245, 247, 251);
    private Ui() { }
    public static JButton button(String text) { JButton b=new JButton(text); b.setFocusPainted(false); b.setBackground(BLUE); b.setForeground(Color.WHITE); return b; }
    public static DefaultTableModel model(String... columns) { return new DefaultTableModel(columns,0) { @Override public boolean isCellEditable(int r,int c) { return false; } }; }
    public static JTable table(DefaultTableModel model) { JTable table=new JTable(model); table.setRowHeight(27); table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION); table.getTableHeader().setBackground(NAVY); table.getTableHeader().setForeground(Color.WHITE); return table; }
    public static void error(Component parent, Exception exception) { String message = exception instanceof SQLIntegrityConstraintViolationException ? "Data tidak dapat dihapus atau plat nomor sudah digunakan oleh data lain." : exception.getMessage(); if (message == null || message.isBlank()) message = "Operasi tidak dapat diproses. Silakan coba lagi."; JOptionPane.showMessageDialog(parent, message, "Terjadi Kesalahan", JOptionPane.ERROR_MESSAGE); }
}
