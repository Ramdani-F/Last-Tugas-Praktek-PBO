package soal3_6;

public class BujurSangkar extends Bentuk {
    private double sisi;

    public BujurSangkar(double sisi) {
        this.nama = "Bujur Sangkar";
        this.warna = "Biru";
        this.sisi = sisi;
    }

    @Override
    public double luas() {
        return sisi * sisi;
    }

    @Override
    public void info() {
        super.info();
        System.out.println("Sisi : " + sisi);
        System.out.println("Luas : " + luas());
    }
}
