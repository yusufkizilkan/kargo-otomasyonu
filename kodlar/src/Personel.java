public class Personel extends Kisi {
    private String unvan;

    public Personel(String adSoyad, String unvan) {
        super(adSoyad);
        this.unvan = unvan;
    }

    @Override
    public String rolGoster() {
        return "Personel: " + unvan;
    }
}