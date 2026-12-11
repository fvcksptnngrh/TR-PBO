package com.rentcar.util;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.SQLIntegrityConstraintViolationException;

/** Encapsulation UI: warna, tabel, tombol, dan pesan error dipusatkan di satu utilitas. */
public final class Ui {
    public static final Color NAVY = new Color(20, 38, 68);
    public static final Color BLUE = new Color(42, 105, 190);
    public static final Color GREEN = new Color(35, 133, 86);
    public static final Color RED = new Color(176, 55, 55);
    public static final Color BG = new Color(245, 247, 251);
    private Ui() { }
    public static JButton button(String text) {
        return button(text, BLUE);
    }
    public static JButton button(String text, Color color) {
        JButton b = new JButton(text);
        b.setFocusPainted(false);
        b.setOpaque(true);
        b.setContentAreaFilled(true);
        b.setBackground(color);
        b.setForeground(Color.BLACK);
        b.setBorder(BorderFactory.createEmptyBorder(8, 14, 8, 14));
        return b;
    }
    public static DefaultTableModel model(String... columns) { return new DefaultTableModel(columns,0) { @Override public boolean isCellEditable(int r,int c) { return false; } }; }
    public static JTable table(DefaultTableModel model) {
        JTable table = new JTable(model);
        table.setRowHeight(27);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        table.setAutoCreateRowSorter(true);
        table.setSelectionBackground(new Color(210, 225, 245));
        table.setSelectionForeground(Color.BLACK);
        table.setShowGrid(true);
        table.setGridColor(new Color(150, 150, 150));
        table.setIntercellSpacing(new Dimension(1, 1));
        table.getTableHeader().setBackground(Color.WHITE);
        table.getTableHeader().setForeground(Color.BLACK);
        table.getTableHeader().setFont(new Font("Arial", Font.BOLD, 12));
        table.getTableHeader().setBorder(BorderFactory.createLineBorder(new Color(120, 120, 120)));
        return table;
    }
    public static void errorMessage(Component parent, String message) {
        JOptionPane.showMessageDialog(parent, message, "Terjadi Kesalahan", JOptionPane.ERROR_MESSAGE);
    }
    public static void error(Component parent, Exception exception) { String message = exception instanceof SQLIntegrityConstraintViolationException ? "Data tidak dapat dihapus karena masih dipakai atau nilainya sudah digunakan." : exception.getMessage(); if (message == null || message.isBlank()) message = "Operasi tidak dapat diproses. Silakan coba lagi."; JOptionPane.showMessageDialog(parent, message, "Terjadi Kesalahan", JOptionPane.ERROR_MESSAGE); }
}
