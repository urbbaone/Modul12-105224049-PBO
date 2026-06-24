public class MySQLDatabaseConnection implements DatabaseRepository {
    @Override
    public void simpanKRS(String mahasiswaId, String krsData) {
        System.out.println("Mengirim data ke MySQL: Menandai KRS untuk " + mahasiswaId);
    }
}