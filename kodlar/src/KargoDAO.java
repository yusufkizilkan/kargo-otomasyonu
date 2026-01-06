import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class KargoDAO {

    // 1. GÜNCELLENMİŞ EKLEME
    public void kargoEkle(String gonderici, String alici, String adres) {
        // Varsayılan olarak kurye 'Atanmadı' olacak
        String sql = "INSERT INTO kargolar(gonderici, alici, adres, durum, tarih, kurye) VALUES(?,?,?,'Kabul Edildi', date('now'), 'Atanmadı')";

        try (Connection conn = DatabaseHelper.baglan();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, gonderici);
            pstmt.setString(2, alici);
            pstmt.setString(3, adres);
            pstmt.executeUpdate();
        } catch (Exception e) { System.out.println(e.getMessage()); }
    }

    // 2. GÜNCELLENMİŞ LİSTELEME
    public List<Kargo> tumKargolariGetir() {
        List<Kargo> liste = new ArrayList<>();
        String sql = "SELECT * FROM kargolar";

        try (Connection conn = DatabaseHelper.baglan();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Kargo k = new Kargo(
                        rs.getInt("id"),
                        rs.getString("gonderici"),
                        rs.getString("alici"),
                        rs.getString("adres"),
                        rs.getString("durum"),
                        rs.getString("tarih"),
                        rs.getString("kurye") // YENİ
                );
                liste.add(k);
            }
        } catch (Exception e) { System.out.println(e.getMessage()); }
        return liste;
    }

    // 3. MEVCUT DURUM GÜNCELLEME (Aynen kalsın)
    public void durumGuncelle(int id, String yeniDurum) {
        String sql = "UPDATE kargolar SET durum = ? WHERE id = ?";
        try (Connection conn = DatabaseHelper.baglan(); PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, yeniDurum);
            pstmt.setInt(2, id);
            pstmt.executeUpdate();
        } catch (Exception e) { System.out.println(e.getMessage()); }
    }

    // 4. YENİ METOT: KURYE ATA
    public void kuryeAta(int id, String kuryeAdi) {
        String sql = "UPDATE kargolar SET kurye = ?, durum = 'Dağıtımda' WHERE id = ?";
        try (Connection conn = DatabaseHelper.baglan(); PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, kuryeAdi);
            pstmt.setInt(2, id);
            pstmt.executeUpdate();
        } catch (Exception e) { System.out.println(e.getMessage()); }
    }
}