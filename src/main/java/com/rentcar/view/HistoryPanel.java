package com.rentcar.view;

import com.rentcar.dao.RentalDao;
import com.rentcar.model.Rental;
import com.rentcar.util.Ui;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.math.BigDecimal;

/** View riwayat: filter status dan total pendapatan transaksi yang sudah kembali. */
public class HistoryPanel extends JPanel {
    private final RentalDao dao=new RentalDao(); private final DefaultTableModel model=Ui.model("ID","Pelanggan","Kendaraan","Tanggal Sewa","Rencana Kembali","Kembali Aktual","Lama Hari","Total Biaya","Status");private final JTable table=Ui.table(model);private final JComboBox<String> filter=new JComboBox<>(new String[]{"Semua","Disewa","Dikembalikan"});private final JLabel income=new JLabel("Total pendapatan: Rp 0");
    public HistoryPanel(){super(new BorderLayout(10,10));setBackground(Ui.BG);setBorder(BorderFactory.createEmptyBorder(15,15,15,15));JPanel top=new JPanel(new FlowLayout(FlowLayout.LEFT));top.setOpaque(false);top.add(new JLabel("Filter status:"));top.add(filter);JButton refresh=Ui.button("Muat Ulang");top.add(refresh);top.add(income);add(top,BorderLayout.NORTH);add(new JScrollPane(table));filter.addActionListener(e->load());refresh.addActionListener(e->load());load();}
    private void load(){model.setRowCount(0);try{String selected=(String)filter.getSelectedItem();java.util.List<Rental> rows="Semua".equals(selected)?dao.findAll():dao.findByStatus(selected);for(Rental r:rows)model.addRow(new Object[]{r.getId(),r.getPelangganNama(),r.getKendaraanNama(),r.getTanggalSewa(),r.getTanggalRencanaKembali(),r.getTanggalKembali(),r.getLamaHari(),r.getTotalBiaya(),r.getStatus()});BigDecimal total=dao.returnedIncome();income.setText("Total pendapatan: Rp "+total.toPlainString());}catch(Exception e){Ui.error(this,e);}}
}
