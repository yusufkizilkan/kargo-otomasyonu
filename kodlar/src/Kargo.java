public class Kargo {
    private int id;
    private String gondericiAdi;
    private String aliciAdi;
    private String adres;
    private String durum;
    private String tarih;
    private String kurye; // YENİ: Kurye bilgisi

    public Kargo(int id, String gondericiAdi, String aliciAdi, String adres, String durum, String tarih, String kurye) {
        this.id = id;
        this.gondericiAdi = gondericiAdi;
        this.aliciAdi = aliciAdi;
        this.adres = adres;
        this.durum = durum;
        this.tarih = tarih;
        this.kurye = kurye;
    }

    public int getId() { return id; }
    public String getGondericiAdi() { return gondericiAdi; }
    public String getAliciAdi() { return aliciAdi; }
    public String getAdres() { return adres; }
    public String getDurum() { return durum; }
    public String getTarih() { return tarih; }
    public String getKurye() { return kurye; } // YENİ GETTER
}