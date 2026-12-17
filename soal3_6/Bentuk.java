package soal3_6;

// Soal 6: abstract class
public abstract class Bentuk {
    // Soal 4: protected (hanya bisa diakses kelas turunan)
    protected String nama;
    protected String warna;

    // Soal 5: getter & setter
    public String getNama() { return nama; }
    public void setNama(String nama) { this.nama = nama; }

    public String getWarna() { return warna; }
    public void setWarna(String warna) { this.warna = warna; }

    public abstract double luas();

    // Soal 3: info di superclass
    public void info() {
        System.out.println("Nama  : " + nama);
        System.out.println("Warna : " + warna);
    }
}
