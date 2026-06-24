public class SkemaMBKM implements StrategiKalkulasiUKT {
    @Override
    public double hitungTarif(int totalSKS) {
        System.out.println("[MBKM] Mendapatkan insentif subsidi konversi SKS.");
        return (totalSKS * 150000); 
    }
}