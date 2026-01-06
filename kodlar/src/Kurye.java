// Kurye de bir kişidir, ama ekstra olarak 'Aracı' vardır.
public class Kurye extends Kisi {
    private String aracPlaka;

    public Kurye(String adSoyad, String aracPlaka) {
        super(adSoyad); // Atadan (Kisi) ismi al
        this.aracPlaka = aracPlaka;
    }

    public String getAracPlaka() {
        return aracPlaka;
    }

    @Override
    public String rolGoster() {
        return "Kurye (Araç: " + aracPlaka + ")";
    }
}