public class JalurInternasional implements StrategiKalkulasiUKT {
    @Override
    public double hitungTarif(int totalSKS) { 
        return 15000000 + (totalSKS * 500000); 
    }
}