package soal3_6;

public class Main {
    public static void main(String[] args) {
        Bentuk[] daftar = {
            new PersegiPanjang(5, 4),
            new BujurSangkar(6),
            new Segitiga(6, 5),
            new Lingkaran(7)
        };

        for (Bentuk b : daftar) {
            b.info();
            System.out.println("-----------------");
        }

        // contoh setter & getter (soal 5)
        daftar[0].setNama("Persegi Panjang Baru");
        System.out.println("Nama baru: " + daftar[0].getNama());
    }
}
