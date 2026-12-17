package soal3_6;

public class PersegiPanjang extends Bentuk {
    private double panjang, lebar;

    public PersegiPanjang(double panjang, double lebar) {
        this.nama = "Persegi Panjang";
        this.warna = "Merah";
        this.panjang = panjang;
        this.lebar = lebar;
    }

    @Override
    public double luas() {
        return panjang * lebar;
    }

    @Override
    public void info() {
        super.info();
        System.out.println("Panjang : " + panjang);
        System.out.println("Lebar   : " + lebar);
        System.out.println("Luas    : " + luas());
    }
}
