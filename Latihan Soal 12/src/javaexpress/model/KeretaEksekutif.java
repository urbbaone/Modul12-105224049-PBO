package javaexpress.model;

public class KeretaEksekutif extends Kereta {
    private static final double HARGA_PER_KM = 2500;

    public KeretaEksekutif(String kode, String nama, String rute, int kapasitas) {
        super(kode, nama, rute, kapasitas);
    }

    public double getHargaPerKm() { return HARGA_PER_KM; }

    @Override
    public String toString() {
        return super.toString() + " [Eksekutif]";
    }
}