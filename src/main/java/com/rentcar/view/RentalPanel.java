package com.rentcar.view;

import com.rentcar.dao.*;
import com.rentcar.model.*;
import com.rentcar.service.RentalService;
import com.rentcar.util.Validator;
import com.rentcar.util.Ui;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.LocalDate;

/** View transaksi sewa: perhitungan dan transaksi diserahkan kepada RentalService. */
public class RentalPanel extends JPanel {
    private final RentalDao rentalDao=new RentalDao(); private final CustomerDao customerDao=new CustomerDao(); private final VehicleDao vehicleDao=new VehicleDao(); private final RentalService service=new RentalService(vehicleDao,rentalDao); private final DefaultTableModel model=Ui.model("ID","Pelanggan","Kendaraan","Mulai","Rencana Kembali","Hari","Total Biaya","Status"); private final JTable table=Ui.table(model);
    public RentalPanel(){super(new BorderLayout(10,10));setBackground(Ui.BG);setBorder(BorderFactory.createEmptyBorder(15,15,15,15));JPanel top=new JPanel(new FlowLayout(FlowLayout.LEFT));top.setOpaque(false);JButton add=Ui.button("+ Transaksi Sewa"),refresh=Ui.button("Muat Ulang");top.add(add);top.add(refresh);add(top,BorderLayout.NORTH);add(new JScrollPane(table));add.addActionListener(e->form());refresh.addActionListener(e->load());load();}
    private void load(){model.setRowCount(0);try{for(Rental r:rentalDao.findAll())model.addRow(new Object[]{r.getId(),r.getPelangganNama(),r.getKendaraanNama(),r.getTanggalSewa(),r.getTanggalRencanaKembali(),r.getLamaHari(),r.getTotalBiaya(),r.getStatus()});}catch(Exception e){Ui.error(this,e);}}
    private void form(){java.util.List<Customer> customers;java.util.List<Vehicle> vehicles;try{customers=customerDao.findAll();vehicles=vehicleDao.findAll().stream().filter(v->"Tersedia".equals(v.getStatus())).toList();}catch(Exception e){Ui.error(this,e);return;}if(customers.isEmpty()||vehicles.isEmpty()){JOptionPane.showMessageDialog(this,"Pastikan data pelanggan dan kendaraan tersedia terlebih dahulu.");return;}JComboBox<CustomerItem> customer=new JComboBox<>();for(Customer c:customers)customer.addItem(new CustomerItem(c));JComboBox<VehicleItem> vehicle=new JComboBox<>();for(Vehicle v:vehicles)vehicle.addItem(new VehicleItem(v));JTextField mulai=new JTextField(LocalDate.now().toString()),kembali=new JTextField(LocalDate.now().plusDays(1).toString());JPanel p=new JPanel(new GridLayout(0,2,8,8));p.add(new JLabel("Pelanggan"));p.add(customer);p.add(new JLabel("Kendaraan tersedia"));p.add(vehicle);p.add(new JLabel("Tanggal sewa (YYYY-MM-DD)"));p.add(mulai);p.add(new JLabel("Rencana kembali (YYYY-MM-DD)"));p.add(kembali);if(JOptionPane.showConfirmDialog(this,p,"Transaksi Penyewaan",JOptionPane.OK_CANCEL_OPTION)==JOptionPane.OK_OPTION)try{LocalDate d1=Validator.tanggal(mulai.getText(),"Tanggal sewa");LocalDate d2=Validator.tanggal(kembali.getText(),"Tanggal kembali");Validator.rentangTanggal(d1,d2);service.prosesSewa(((VehicleItem)vehicle.getSelectedItem()).vehicle.getId(),((CustomerItem)customer.getSelectedItem()).customer.getId(),d1,d2);JOptionPane.showMessageDialog(this,"Penyewaan berhasil.");load();}catch(Exception e){Ui.error(this,e);}}
    private record CustomerItem(Customer customer){public String toString(){return customer.getNama()+" - "+customer.getNoHp();}}
    private record VehicleItem(Vehicle vehicle){public String toString(){return vehicle.getNama()+" - "+vehicle.getPlatNomor()+" (Rp "+vehicle.getHargaPerHari()+")";}}
}
