package com.rentcar.view;

import com.rentcar.dao.VehicleDao;
import com.rentcar.model.*;
import com.rentcar.util.Validator;
import com.rentcar.util.Ui;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.math.BigDecimal;
import java.sql.SQLIntegrityConstraintViolationException;

/** View CRUD kendaraan: form memakai model dan DAO, status tidak dapat diedit manual. */
public class VehiclePanel extends JPanel {
    private final VehicleDao dao=new VehicleDao(); private final DefaultTableModel model=Ui.model("ID","Nama Kendaraan","Jenis","Plat Nomor","Harga/Hari","Status"); private final JTable table=Ui.table(model);
    public VehiclePanel() { super(new BorderLayout(10,10)); setBackground(Ui.BG); setBorder(BorderFactory.createEmptyBorder(15,15,15,15)); JPanel top=new JPanel(new FlowLayout(FlowLayout.LEFT)); top.setOpaque(false); JButton add=Ui.button("+ Tambah"),edit=Ui.button("Edit"),del=Ui.button("Hapus"),refresh=Ui.button("Muat Ulang"); top.add(add);top.add(edit);top.add(del);top.add(refresh); add(top,BorderLayout.NORTH);add(new JScrollPane(table)); add.addActionListener(e->form(null)); edit.addActionListener(e->{int r=table.getSelectedRow();if(r>=0)form((int)model.getValueAt(r,0));}); del.addActionListener(e->delete()); refresh.addActionListener(e->load()); load(); }
    private void load() { model.setRowCount(0); try { for(Vehicle v:dao.findAll()) model.addRow(new Object[]{v.getId(),v.getNama(),v.getJenis(),v.getPlatNomor(),v.getHargaPerHari(),v.getStatus()}); } catch(Exception e) { Ui.error(this,e); } }
    private void form(Integer id) { JTextField nama=new JTextField(),plat=new JTextField(),harga=new JTextField(); JComboBox<String> jenis=new JComboBox<>(new String[]{"Mobil","Motor"}); JLabel status=new JLabel("Tersedia (diatur otomatis oleh transaksi)"); Vehicle old=null; try { if(id!=null) { old=dao.findById(id).orElseThrow(); nama.setText(old.getNama());plat.setText(old.getPlatNomor());harga.setText(old.getHargaPerHari().toPlainString());jenis.setSelectedItem(old.getJenis());status.setText(old.getStatus()); } } catch(Exception e) { Ui.error(this,e); return; } JPanel p=new JPanel(new GridLayout(0,2,8,8)); p.add(new JLabel("Nama"));p.add(nama);p.add(new JLabel("Jenis"));p.add(jenis);p.add(new JLabel("Plat nomor"));p.add(plat);p.add(new JLabel("Harga per hari"));p.add(harga);p.add(new JLabel("Status"));p.add(status); if(JOptionPane.showConfirmDialog(this,p,id==null?"Tambah Kendaraan":"Edit Kendaraan",JOptionPane.OK_CANCEL_OPTION)==JOptionPane.OK_OPTION) try { Vehicle v="Motor".equals(jenis.getSelectedItem())?new Motorcycle():new Car(); v.setNama(Validator.wajib(nama.getText(),"Nama kendaraan"));v.setPlatNomor(Validator.wajib(plat.getText(),"Plat nomor"));v.setHargaPerHari(Validator.harga(harga.getText())); if(id==null)dao.save(v);else{v.setId(id);dao.update(v);} load(); } catch(SQLIntegrityConstraintViolationException e) { Ui.errorMessage(this,"Plat nomor sudah digunakan. Silakan masukkan plat nomor lain."); } catch(Exception e) { Ui.error(this,e); } }
    private void delete() { int r=table.getSelectedRow(); if(r<0){JOptionPane.showMessageDialog(this,"Pilih kendaraan dahulu.");return;} if(JOptionPane.showConfirmDialog(this,"Hapus kendaraan ini?")==JOptionPane.YES_OPTION) try { dao.delete((int)model.getValueAt(r,0));load(); } catch(java.sql.SQLIntegrityConstraintViolationException e) { Ui.errorMessage(this,"Kendaraan tidak dapat dihapus karena sudah memiliki transaksi penyewaan."); } catch(Exception e) { Ui.error(this,e); } }
}
