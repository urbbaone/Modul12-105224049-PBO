public class KuliahPraktikum implements PraktikumMataKuliah {
    private String nama;
    private int sks;

    public KuliahPraktikum(String nama, int sks) {
        this.nama = nama;
        this.sks = sks;
    }

    @Override public String getNama() { return nama; }
    @Override public int getSKS() { return sks; }

    @Override
    public void alokasiAsistenLab() {
        System.out.println("Asisten Lab berhasil dialokasikan untuk praktikum " + nama);
    }

    @Override
    public void cekPeralatanPraktikum() {
        System.out.println("Peralatan laboratorium untuk " + nama + " telah diverifikasi siap.");
    }
}