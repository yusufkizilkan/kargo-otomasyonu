public class Musteri extends Kisi {
    private String adres;

    public Musteri(String adSoyad, String adres) {
        super(adSoyad); // Ata sınıfın (Kisi) yapıcısını çağır
        this.adres = adres;
        System.out.println("Arka Planda OOP Çalıştı: Yeni Müşteri Nesnesi Oluşturuldu -> " + adSoyad);
    }

    public String getAdres() {
        return adres;
    }

    @Override
    public String rolGoster() {
        return "Müşteri";
    }
}