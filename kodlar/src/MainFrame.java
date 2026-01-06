import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

public class MainFrame extends JFrame {
    private JTextField txtGonderici, txtAlici, txtAdres;
    private JTable table;
    private DefaultTableModel model;
    private KargoDAO dao;

    public MainFrame() {
        dao = new KargoDAO(); // Veritabanı bağlantısını başlat

        // --- PENCERE AYARLARI ---
        setTitle("Kargo Otomasyon Sistemi");
        setSize(900, 550); // Biraz genişlettik
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // --- 1. ÜST PANEL (GİRİŞ KUTULARI) ---
        JPanel panelInput = new JPanel(new GridLayout(4, 2, 10, 10));
        panelInput.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        panelInput.setBackground(new Color(245, 245, 245));

        panelInput.add(new JLabel("Gönderici Adı:"));
        txtGonderici = new JTextField();
        panelInput.add(txtGonderici);

        panelInput.add(new JLabel("Alıcı Adı:"));
        txtAlici = new JTextField();
        panelInput.add(txtAlici);

        panelInput.add(new JLabel("Teslimat Adresi:"));
        txtAdres = new JTextField();
        panelInput.add(txtAdres);

        JButton btnEkle = new JButton("KARGO KAYDI OLUŞTUR");
        btnEkle.setBackground(new Color(30, 144, 255)); // Dodger Blue
        btnEkle.setForeground(Color.WHITE);
        btnEkle.setFont(new Font("Arial", Font.BOLD, 12));
        panelInput.add(new JLabel("")); // Boşluk
        panelInput.add(btnEkle);

        add(panelInput, BorderLayout.NORTH);

        // --- 2. ORTA PANEL (TABLO) ---
        // Sütunlara "Kurye" bilgisini de ekledik
        String[] columns = {"ID", "Gönderici", "Alıcı", "Adres", "Durum", "Tarih", "Kurye"};
        model = new DefaultTableModel(columns, 0);
        table = new JTable(model);
        table.setRowHeight(25); // Satırları biraz genişletelim, okunaklı olsun
        
        JScrollPane scrollPane = new JScrollPane(table);
        add(scrollPane, BorderLayout.CENTER);

        // --- 3. SAĞ TIK MENÜSÜ (POPUP MENU) ---
        JPopupMenu popupMenu = new JPopupMenu();
        JMenuItem itemKurye = new JMenuItem("Kurye Ata & Dağıtıma Çıkar");
        JMenuItem itemTeslim = new JMenuItem("Durumu: Teslim Edildi Yap");

        popupMenu.add(itemKurye);
        popupMenu.addSeparator(); // Araya çizgi çek
        popupMenu.add(itemTeslim);

        // A) KURYE ATA SEÇENEĞİ
        itemKurye.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int seciliSatir = table.getSelectedRow();
                if (seciliSatir != -1) {
                    // ID'yi güvenli şekilde al
                    Object idObj = model.getValueAt(seciliSatir, 0);
                    int id = Integer.parseInt(idObj.toString());
                    
                    // Kullanıcıdan Kurye İsmi İste
                    String kuryeAdi = JOptionPane.showInputDialog(MainFrame.this, "Atanacak Kurye Adı:");
                    
                    if (kuryeAdi != null && !kuryeAdi.trim().isEmpty()) {
                        // OOP KULLANIMI: Kurye nesnesi oluşturuyoruz
                        Kurye yeniKurye = new Kurye(kuryeAdi, "34 VR 001");
                        
                        // Veritabanına kaydet
                        dao.kuryeAta(id, yeniKurye.getAdSoyad());
                        
                        // Listeyi yenile
                        tabloyuGuncelle();
                        JOptionPane.showMessageDialog(MainFrame.this, kuryeAdi + " kuryesi atandı ve durum 'Dağıtımda' yapıldı.");
                    }
                } else {
                    JOptionPane.showMessageDialog(MainFrame.this, "Lütfen tablodan bir kargo seçin!");
                }
            }
        });

        // B) TESLİM EDİLDİ SEÇENEĞİ
        itemTeslim.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                seciliKargoyuGuncelle("Teslim Edildi");
            }
        });

        // Menüyü tabloya bağla
        table.setComponentPopupMenu(popupMenu);

        // --- 4. EKLE BUTONU OLAYI ---
        btnEkle.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String gonderici = txtGonderici.getText();
                String alici = txtAlici.getText();
                String adres = txtAdres.getText();

                if(!gonderici.isEmpty() && !alici.isEmpty()) {
                    // OOP KULLANIMI: Müşteri nesneleri üzerinden işlem yapıyoruz
                    Musteri gonderenMusteri = new Musteri(gonderici, "Tel Yok");
                    Musteri aliciMusteri = new Musteri(alici, adres);

                    dao.kargoEkle(gonderenMusteri.getAdSoyad(), aliciMusteri.getAdSoyad(), aliciMusteri.getAdres());
                    
                    tabloyuGuncelle();
                    
                    // Temizlik
                    txtGonderici.setText("");
                    txtAlici.setText("");
                    txtAdres.setText("");
                    JOptionPane.showMessageDialog(MainFrame.this, "Kargo Kaydı Oluşturuldu!");
                } else {
                    JOptionPane.showMessageDialog(MainFrame.this, "Lütfen tüm alanları doldurun!");
                }
            }
        });

        // Uygulama açılınca verileri getir
        tabloyuGuncelle();
    }

    // --- YARDIMCI METOTLAR ---

    private void tabloyuGuncelle() {
        model.setRowCount(0); // Temizle
        List<Kargo> kargolar = dao.tumKargolariGetir(); // Getir
        
        for (Kargo k : kargolar) {
            Object[] row = {
                k.getId(), 
                k.getGondericiAdi(), 
                k.getAliciAdi(), 
                k.getAdres(), 
                k.getDurum(), 
                k.getTarih(),
                k.getKurye() // Kurye bilgisini de ekledik
            };
            model.addRow(row);
        }
    }

    private void seciliKargoyuGuncelle(String yeniDurum) {
        int seciliSatir = table.getSelectedRow();
        if (seciliSatir != -1) {
            Object idObj = model.getValueAt(seciliSatir, 0);
            int id = Integer.parseInt(idObj.toString());

            dao.durumGuncelle(id, yeniDurum);
            tabloyuGuncelle();
            JOptionPane.showMessageDialog(this, "Durum Güncellendi: " + yeniDurum);
        } else {
            JOptionPane.showMessageDialog(this, "Lütfen bir kargo seçin!");
        }
    }

    public static void main(String[] args) {
        // Önce tabloyu oluştur (DatabaseHelper'dan)
        DatabaseHelper.tabloOlustur();

        // Arayüzü başlat
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new MainFrame().setVisible(true);
            }
        });
    }
}