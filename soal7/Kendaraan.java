package soal7;

public class Kendaraan {
    protected String model;

    public Kendaraan(String model) {
        this.model = model;
    }

    public void informasi() {
        System.out.println("Model : " + model);
    }
}
