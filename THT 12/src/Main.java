public class Main {
    public static void main(String[] args) {
        System.out.println("--- SIMULASI OPERASIONAL SIAKAD BARU ---\n");

        // Skenario 1: Mahasiswa Internasional / DB Lama (MySQL)
        System.out.println("[Skenario 1: Mahasiswa Internasional / DB Lama]");
        DatabaseRepository mysqlDb = new MySQLDatabaseConnection();
        StrategiKalkulasiUKT jalurInter = new JalurInternasional();
        
        SistemKRSManager s1 = new SistemKRSManager(mysqlDb, jalurInter);
        s1.tambahMataKuliah(new KuliahTeori("Kriptografi Modern", 3));
        
        KuliahPraktikum p1 = new KuliahPraktikum("Praktikum Jaringan Komputer", 1);
        s1.tambahMataKuliah(p1);
        p1.alokasiAsistenLab(); 
        
        System.out.println("Total Tagihan: Rp " + s1.hitungTagihanUKT());
        s1.prosesFinalisasiKRS("105224049_Bagas_Internasional");

        System.out.println("--------------------------------------------------\n");

        // Skenario 2: Migrasi NoSQL Cloud + Skema MBKM Baru
        System.out.println("[Skenario 2: Migrasi Cloud NoSQL & Skema MBKM]");
        DatabaseRepository cloudDb = new CloudNoSQLDatabaseConnection();
        StrategiKalkulasiUKT skemaMBKM = new SkemaMBKM();
        
        SistemKRSManager s2 = new SistemKRSManager(cloudDb, skemaMBKM);
        s2.tambahMataKuliah(new KuliahTeori("Magang Industri Teknologi", 20));
        
        System.out.println("Total Tagihan MBKM: Rp " + s2.hitungTagihanUKT());
        s2.prosesFinalisasiKRS("105224049_Bagas_MBKM");
    }
}