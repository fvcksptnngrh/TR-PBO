package com.rentcar.view;

import com.rentcar.dao.RentalDao;
import com.rentcar.model.Rental;
import com.rentcar.service.RentalService;
import com.rentcar.dao.VehicleDao;
import com.rentcar.util.Ui;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

/** View pengembalian: proses status dilakukan RentalService dalam transaksi. */
public class ReturnPanel extends JPanel {
    private final RentalDao dao=new RentalDao(); private final RentalService service=new RentalService(new VehicleDao(),dao); private final DefaultTableModel model=Ui.model("ID Sewa","Pelanggan","Kendaraan","Rencana Kembali","Total Biaya");private final JTable table=Ui.table(model);
    public ReturnPanel(){super(new BorderLayout(10,10));setBackground(Ui.BG);setBorder(BorderFactory.createEmptyBorder(15,15,15,15));JPanel top=new JPanel(new FlowLayout(FlowLayout.LEFT));top.setOpaque(false);JButton back=Ui.button("Proses Pengembalian"),refresh=Ui.button("Muat Ulang");top.add(back);top.add(refresh);add(top,BorderLayout.NORTH);add(new JScrollPane(table));back.addActionListener(e->processReturn());refresh.addActionListener(e->load());load();}
    private void load(){model.setRowCount(0);try{for(Rental r:dao.findByStatus("Disewa"))model.addRow(new Object[]{r.getId(),r.getPelangganNama(),r.getKendaraanNama(),r.getTanggalRencanaKembali(),r.getTotalBiaya()});}catch(Exception e){Ui.error(this,e);}}
    private void processReturn(){int row=table.getSelectedRow();if(row<0){JOptionPane.showMessageDialog(this,"Pilih transaksi yang akan dikembalikan.");return;}if(JOptionPane.showConfirmDialog(this,"Konfirmasi kendaraan sudah dikembalikan?","Pengembalian",JOptionPane.YES_NO_OPTION)!=JOptionPane.YES_OPTION)return;try{service.prosesPengembalian((int)model.getValueAt(row,0));JOptionPane.showMessageDialog(this,"Pengembalian berhasil dicatat.");load();}catch(Exception e){Ui.error(this,e);}}
}
