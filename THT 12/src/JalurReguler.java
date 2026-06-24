public class JalurReguler implements StrategiKalkulasiUKT {
    @Override
    public double hitungTarif(int totalSKS) { 
        return 5000000 + (totalSKS * 250000); 
    }
}