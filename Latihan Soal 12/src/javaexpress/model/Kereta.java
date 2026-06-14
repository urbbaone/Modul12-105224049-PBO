package javaexpress.model;

public class Kereta {
    protected String kode;
    protected String nama;
    protected String rute;
    protected int kapasitas;
    protected int sisaKursi;

    public Kereta(String kode, String nama, String rute, int kapasitas) {
        this.kode = kode;
        this.nama = nama;
        this.rute = rute;
        this.kapasitas = kapasitas;
        this.sisaKursi = kapasitas;
    }

    public String getKode()            { return kode; }
    public String getNama()            { return nama; }
    public String getRute()            { return rute; }
    public int getKapasitas()          { return kapasitas; }
    public int getSisaKursi()          { return sisaKursi; }

    public void kurangiKursi(int jumlah) {
        if (jumlah > sisaKursi) throw new IllegalStateException("Kursi tidak cukup");
        sisaKursi -= jumlah;
    }

    @Override
    public String toString() {
        return String.format("%-5s | %-20s | %-11s | %d/%d", kode, nama, rute, sisaKursi, kapasitas);
    }
}