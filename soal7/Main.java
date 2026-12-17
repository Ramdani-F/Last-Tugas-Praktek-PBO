package soal7;

public class Main {
    public static void main(String[] args) {
        Kendaraan k1 = new Mobil("Sedan", "Toyota Camry", "Darat");
        Kendaraan k2 = new Pesawat("Jet", "Boeing 737", "Udara");
        Kendaraan k3 = new KapalLaut("Kargo", "KM Sinabung", "Laut");

        k1.informasi();
        System.out.println();
        k2.informasi();
        System.out.println();
        k3.informasi();
    }
}
