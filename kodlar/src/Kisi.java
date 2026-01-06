// Kapsülleme ve Kalıtım Örneği
public abstract class Kisi {
    private String adSoyad;
   

    public Kisi(String adSoyad) {
        this.adSoyad = adSoyad;
    }

    // Ortak Metot
    public String getAdSoyad() {
        return adSoyad;
    }

    // Polymorphism (Çok Biçimlilik) Örneği: Herkesin rolü farklıdır
    public abstract String rolGoster();
}