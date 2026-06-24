import java.util.ArrayList;
import java.util.List;

public class SistemKRSManager {
    private DatabaseRepository db;
    private StrategiKalkulasiUKT strategiUKT;
    private PDFGeneratorService pdfService;
    private List<MataKuliah> daftarMatkul;

    public SistemKRSManager(DatabaseRepository db, StrategiKalkulasiUKT strategiUKT) {
        this.db = db;
        this.strategiUKT = strategiUKT;
        this.pdfService = new PDFGeneratorService();
        this.daftarMatkul = new ArrayList<>();
    }

    public void tambahMataKuliah(MataKuliah mk) {
        daftarMatkul.add(mk);
        System.out.println("Berhasil memilih kelas: " + mk.getNama());
    }

    public int hitungTotalSKS() {
        int total = 0;
        for (MataKuliah mk : daftarMatkul) {
            total += mk.getSKS();
        }
        return total;
    }

    public double hitungTagihanUKT() {
        return strategiUKT.hitungTarif(hitungTotalSKS());
    }

    public void prosesFinalisasiKRS(String mahasiswaId) {
        StringBuilder sb = new StringBuilder();
        for (MataKuliah mk : daftarMatkul) {
            sb.append("- ").append(mk.getNama()).append(" (").append(mk.getSKS()).append(" SKS)\n");
        }
        
        db.simpanKRS(mahasiswaId, sb.toString());
        pdfService.cetakKRS(mahasiswaId, sb.toString());
    }
}