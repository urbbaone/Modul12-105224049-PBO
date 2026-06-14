package javaexpress.model;

public class Penumpang {
    private String nik;
    private String nama;

    public Penumpang(String nik, String nama) {
        this.nik = nik;
        this.nama = nama;
    }

    public String getNik()  { return nik; }
    public String getNama() { return nama; }
}