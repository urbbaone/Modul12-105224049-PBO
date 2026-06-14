package javaexpress;

import javaexpress.exception.*;
import javaexpress.model.Kereta;
import javaexpress.repository.*;
import javaexpress.service.*;
import javaexpress.validator.*;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static ReservasiService reservasiService;
    private static KeretaRepository repository;
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        // ---- wiring DI manual ----
        repository = new KeretaRepositoryImpl();
        NikValidator validator = new NikValidatorImpl();
        reservasiService = new ReservasiServiceImpl(repository, validator);

        tampilkanHeader();
        int pilihan;
        try {
            do {
                tampilkanMenu();
                pilihan = bacaPilihan();
                switch (pilihan) {
                    case 1 -> lihatJadwal();
                    case 2 -> pesanTiket();
                    case 3 -> {
                        System.out.println("\nTerima kasih telah menggunakan JAVA EXPRESS!");
                        System.out.println("~ Sampai jumpa di perjalanan berikutnya ~");
                    }
                    default -> System.out.println("Pilihan tidak valid. Silakan coba lagi.\n");
                }
            } while (pilihan != 3);
        } finally {
            tutupSistem();
        }
    }

    // ========================================================================
    //  TAMPILAN
    // ========================================================================

    private static void tampilkanHeader() {
        System.out.println("=".repeat(55));
        System.out.println("    JAVA EXPRESS");
        System.out.println("=".repeat(55));
        System.out.println("         SISTEM RESERVASI TIKET KERETA API INDONESIA");
        System.out.println("         SOLID Principles Applied");
        System.out.println("=".repeat(55));
    }

    private static void tampilkanMenu() {
        System.out.println("─────  MENU UTAMA  ─────");
        System.out.println("  1. Lihat Jadwal Kereta");
        System.out.println("  2. Pesan Tiket");
        System.out.println("  3. Keluar");
        System.out.print("  Pilih [1-3] : ");
    }

    private static int bacaPilihan() {
        try {
            return scanner.nextInt();
        } catch (InputMismatchException e) {
            scanner.nextLine();
            return -1;
        }
    }


    private static void lihatJadwal() {
        System.out.println("\n───  JADWAL KERETA API  ───");
        System.out.println(" KODE  │ NAMA KERETA           │ RUTE        │ KURSI (sisa/kap) │ KELAS");
        System.out.println("───────┼───────────────────────┼─────────────┼──────────────────┼──────────");
        List<Kereta> daftar = repository.findAll();
        for (Kereta k : daftar) {
            String kelas = k instanceof javaexpress.model.KeretaEksekutif ? "Eksekutif" : "Ekonomi";
            System.out.printf(" %-5s │ %-21s │ %-11s │ %d/%-13d │ %s%n",
                k.getKode(), k.getNama(), k.getRute(), k.getSisaKursi(), k.getKapasitas(), kelas);
        }
        System.out.println();
    }


    private static void pesanTiket() {
        System.out.println("\n───  FORM PEMESANAN TIKET  ───");

        System.out.print("  Masukkan kode kereta : ");
        String kode = scanner.next();

        System.out.print("  Masukkan NIK (16 digit): ");
        String nik = scanner.next();

        scanner.nextLine();
        System.out.print("  Masukkan nama penumpang : ");
        String nama = scanner.nextLine();

        int jumlah = 0;
        boolean ok = false;
        while (!ok) {
            System.out.print("  Jumlah tiket : ");
            try {
                jumlah = scanner.nextInt();
                if (jumlah <= 0) {
                    System.out.println("  Jumlah harus > 0.");
                    continue;
                }
                ok = true;
            } catch (InputMismatchException e) {
                System.out.println("  Input harus angka!");
                scanner.nextLine();
            }
        }

        try {
            reservasiService.pesanTiket(kode, nik, nama, jumlah);
            System.out.println("\n  Tiket berhasil dipesan!");
            System.out.println("  Kereta " + nama + " — " + jumlah + " tiket (" + kode + ")\n");
        } catch (DataPenumpangTidakValidException e) {
            System.out.println("\n  Data penumpang tidak valid: " + e.getMessage() + "\n");
        } catch (RuteTidakDitemukanException e) {
            System.out.println("\n  Rute tidak ditemukan: " + e.getMessage() + "\n");
        } catch (TiketHabisException e) {
            System.out.println("\n  Tiket habis: " + e.getMessage());
            System.out.println("     Kereta: " + e.getNamaKereta() + ", Sisa kursi: " + e.getSisaKursi() + "\n");
        }
    }


    private static void tutupSistem() {
        System.out.println("\n[cleanup] Menutup koneksi database (simulasi)...");
        System.out.println("[cleanup] Menyimpan log transaksi (simulasi)...");
        System.out.println("[cleanup] Membebaskan resource memori...");
        if (scanner != null) {
            scanner.close();
            System.out.println("[cleanup] Scanner ditutup.");
        }
        System.out.println("═══════════════════════════════════════════════════");
    }
}