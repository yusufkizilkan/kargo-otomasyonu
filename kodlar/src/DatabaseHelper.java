import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class DatabaseHelper {
    private static final String URL = "jdbc:sqlite:kargo.db";

    public static Connection baglan() {
        Connection conn = null;
        try {
            conn = DriverManager.getConnection(URL);
        } catch (Exception e) {
            System.out.println("Bağlantı Hatası: " + e.getMessage());
        }
        return conn;
    }

    public static void tabloOlustur() {
        // ID kısmının INTEGER PRIMARY KEY AUTOINCREMENT olduğuna emin oluyoruz
       String sql = "CREATE TABLE IF NOT EXISTS kargolar ("
                + "id INTEGER PRIMARY KEY AUTOINCREMENT,"
                + "gonderici TEXT NOT NULL,"
                + "alici TEXT NOT NULL,"
                + "adres TEXT NOT NULL,"
                + "durum TEXT DEFAULT 'Kabul Edildi',"
                + "tarih TEXT,"
                + "kurye TEXT DEFAULT 'Atanmadı'" // YENİ SÜTUN
                + ");";

        try (Connection conn = baglan();
             Statement stmt = conn.createStatement()) {
            stmt.execute(sql);
            System.out.println("Tablo kontrol edildi/oluşturuldu.");
        } catch (Exception e) {
            System.out.println("Tablo Oluşturma Hatası: " + e.getMessage());
        }
    }
}