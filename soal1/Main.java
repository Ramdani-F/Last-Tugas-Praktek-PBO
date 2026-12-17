package soal1;

public class Main {
    public static void main(String[] args) {
        Bentuk b;

        b = new PersegiPanjang(5, 4);
        System.out.println("Luas Persegi Panjang : " + b.luas());

        b = new BujurSangkar(6);
        System.out.println("Luas Bujur Sangkar   : " + b.luas());

        b = new Segitiga(6, 5);
        System.out.println("Luas Segitiga        : " + b.luas());

        b = new Lingkaran(7);
        System.out.println("Luas Lingkaran       : " + b.luas());
    }
}
