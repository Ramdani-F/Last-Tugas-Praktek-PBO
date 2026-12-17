package soal3_6;

public class Lingkaran extends Bentuk {
    private double r;

    public Lingkaran(double r) {
        this.nama = "Lingkaran";
        this.warna = "Kuning";
        this.r = r;
    }

    @Override
    public double luas() {
        return Math.PI * r * r;
    }

    @Override
    public void info() {
        super.info();
        System.out.println("Jari-jari : " + r);
        System.out.println("Luas      : " + luas());
    }
}
