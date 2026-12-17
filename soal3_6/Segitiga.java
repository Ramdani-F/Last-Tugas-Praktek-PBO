package soal3_6;

public class Segitiga extends Bentuk {
    private double alas, tinggi;

    public Segitiga(double alas, double tinggi) {
        this.nama = "Segitiga";
        this.warna = "Hijau";
        this.alas = alas;
        this.tinggi = tinggi;
    }

    @Override
    public double luas() {
        return 0.5 * alas * tinggi;
    }

    @Override
    public void info() {
        super.info();
        System.out.println("Alas   : " + alas);
        System.out.println("Tinggi : " + tinggi);
        System.out.println("Luas   : " + luas());
    }
}
