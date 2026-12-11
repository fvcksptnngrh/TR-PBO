package com.rentcar.view;

import com.rentcar.dao.RoomDao;
import com.rentcar.model.Room;
import com.rentcar.util.Ui;
import com.rentcar.util.Validator;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

/** Tabel kamar memakai nomor urut tampilan; ID database tetap tersembunyi. */
public class RoomPanel extends JPanel {
    private final RoomDao dao = new RoomDao();
    private final DefaultTableModel model = Ui.model("No.", "ID", "Nomor", "Tipe", "Harga/Malam", "Status");
    private final JTable table = Ui.table(model);

    public RoomPanel(boolean admin) {
        setLayout(new BorderLayout(10, 10));
        setBackground(Ui.BG);
        JPanel top = new JPanel(new FlowLayout(FlowLayout.LEFT));
        top.setOpaque(false);
        if (admin) {
            JButton add = Ui.button("+ Tambah"), edit = Ui.button("Edit"), delete = Ui.button("Hapus");
            top.add(add); top.add(edit); top.add(delete);
            add.addActionListener(e -> form(null));
            edit.addActionListener(e -> editSelected());
            delete.addActionListener(e -> deleteSelected());
        }
        JButton refresh = Ui.button("Muat Ulang");
        top.add(refresh);
        refresh.addActionListener(e -> load());
        add(top, BorderLayout.NORTH);
        add(new JScrollPane(table));
        table.getColumnModel().removeColumn(table.getColumnModel().getColumn(1));
        load();
    }

    private void load() {
        model.setRowCount(0);
        try {
            int no = 1;
            for (Room room : dao.all()) {
                model.addRow(new Object[]{no++, room.getId(), room.getNomor(), room.getTipe(), room.getHarga(), room.getStatus()});
            }
        } catch (Exception e) { Ui.error(this, e); }
    }

    private Integer selectedId() {
        int viewRow = table.getSelectedRow();
        if (viewRow < 0) return null;
        int modelRow = table.convertRowIndexToModel(viewRow);
        return (Integer) model.getValueAt(modelRow, 1);
    }

    private void editSelected() { Integer id = selectedId(); if (id != null) form(id); else Ui.errorMessage(this, "Pilih kamar yang ingin diedit terlebih dahulu."); }

    private void deleteSelected() {
        Integer id = selectedId();
        if (id == null) { Ui.errorMessage(this, "Pilih kamar yang ingin dihapus terlebih dahulu."); return; }
        if (JOptionPane.showConfirmDialog(this, "Hapus kamar yang dipilih?", "Konfirmasi Hapus", JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION) {
            try { dao.delete(id); load(); } catch (Exception e) { Ui.error(this, e); }
        }
    }

    private void form(Integer id) {
        JTextField number = new JTextField(), price = new JTextField();
        JComboBox<String> type = new JComboBox<>(new String[]{"Standard", "Deluxe", "Suite"});
        JPanel form = new JPanel(new GridLayout(0, 2, 8, 8));
        form.add(new JLabel("Nomor kamar")); form.add(number);
        form.add(new JLabel("Tipe kamar")); form.add(type);
        form.add(new JLabel("Harga per malam")); form.add(price);
        if (JOptionPane.showConfirmDialog(this, form, id == null ? "Tambah Kamar" : "Edit Kamar", JOptionPane.OK_CANCEL_OPTION) == JOptionPane.OK_OPTION) {
            try {
                Room room = new Room();
                room.setNomor(Validator.wajib(number.getText(), "Nomor kamar"));
                room.setTipe((String) type.getSelectedItem());
                room.setHarga(Validator.harga(price.getText()));
                if (id == null) dao.save(room); else { room.setId(id); dao.update(room); }
                load();
            } catch (Exception e) { Ui.error(this, e); }
        }
    }
}
