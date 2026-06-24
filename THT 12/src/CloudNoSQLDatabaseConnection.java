public class CloudNoSQLDatabaseConnection implements DatabaseRepository {
    @Override
    public void simpanKRS(String mahasiswaId, String krsData) {
        System.out.println("Mengirim data ke Infrastruktur Cloud NoSQL (Skalabilitas Tinggi) -> " + mahasiswaId);
    }
}