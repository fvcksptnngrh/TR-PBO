package com.rentcar.view;

import com.rentcar.dao.CustomerDao;
import com.rentcar.model.Customer;
import com.rentcar.util.Validator;
import com.rentcar.util.Ui;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

/** View CRUD pelanggan dengan encapsulated Customer model dan validasi terpusat. */
public class CustomerPanel extends JPanel {
    private final CustomerDao dao=new CustomerDao(); private final DefaultTableModel model=Ui.model("ID","Nama","No. HP","Alamat"); private final JTable table=Ui.table(model);
    public CustomerPanel() { super(new BorderLayout(10,10)); setBackground(Ui.BG); setBorder(BorderFactory.createEmptyBorder(15,15,15,15)); JPanel top=new JPanel(new FlowLayout(FlowLayout.LEFT));top.setOpaque(false); JButton add=Ui.button("+ Tambah Pelanggan"),edit=Ui.button("Edit"),del=Ui.button("Hapus"),refresh=Ui.button("Muat Ulang");top.add(add);top.add(edit);top.add(del);top.add(refresh);add(top,BorderLayout.NORTH);add(new JScrollPane(table));add.addActionListener(e->form(null));edit.addActionListener(e->{int r=table.getSelectedRow();if(r>=0)form((int)model.getValueAt(r,0));});del.addActionListener(e->delete());refresh.addActionListener(e->load());load(); }
    private void load() { model.setRowCount(0); try { for(Customer c:dao.findAll())model.addRow(new Object[]{c.getId(),c.getNama(),c.getNoHp(),c.getAlamat()}); }catch(Exception e){Ui.error(this,e);} }
    private void form(Integer id) { JTextField nama=new JTextField(),hp=new JTextField();JTextArea alamat=new JTextArea(3,18); try { if(id!=null){Customer c=dao.findById(id).orElseThrow();nama.setText(c.getNama());hp.setText(c.getNoHp());alamat.setText(c.getAlamat());} }catch(Exception e){Ui.error(this,e);return;} JPanel p=new JPanel(new GridLayout(0,2,8,8));p.add(new JLabel("Nama"));p.add(nama);p.add(new JLabel("No. HP"));p.add(hp);p.add(new JLabel("Alamat"));p.add(new JScrollPane(alamat));if(JOptionPane.showConfirmDialog(this,p,id==null?"Tambah Pelanggan":"Edit Pelanggan",JOptionPane.OK_CANCEL_OPTION)==JOptionPane.OK_OPTION)try{Customer c=new Customer();c.setNama(Validator.wajib(nama.getText(),"Nama"));c.setNoHp(Validator.hp(hp.getText()));c.setAlamat(alamat.getText().trim());if(id==null)dao.save(c);else{c.setId(id);dao.update(c);}load();}catch(Exception e){Ui.error(this,e);} }
    private void delete(){int r=table.getSelectedRow();if(r<0){JOptionPane.showMessageDialog(this,"Pilih pelanggan dahulu.");return;}if(JOptionPane.showConfirmDialog(this,"Hapus pelanggan ini?")==JOptionPane.YES_OPTION)try{dao.delete((int)model.getValueAt(r,0));load();}catch(java.sql.SQLIntegrityConstraintViolationException e){Ui.errorMessage(this,"Pelanggan tidak dapat dihapus karena sudah memiliki transaksi penyewaan.");}catch(Exception e){Ui.error(this,e);}}
}
