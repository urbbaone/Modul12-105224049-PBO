package javaexpress.repository;

import javaexpress.model.Kereta;
import javaexpress.model.KeretaEksekutif;
import javaexpress.model.KeretaEkonomi;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * S — hanya mengelola data kereta dalam memori.
 */
public class KeretaRepositoryImpl implements KeretaRepository {
    private final List<Kereta> daftarKereta = new ArrayList<>();

    public KeretaRepositoryImpl() {
        daftarKereta.add(new KeretaEksekutif("K01", "Argo Bromo",      "JKT - SBY", 50));
        daftarKereta.add(new KeretaEksekutif("K02", "Parahyangan",     "JKT - BDG", 15));
        daftarKereta.add(new KeretaEksekutif("K03", "Taksaka",         "JKT - YK",  40));
        daftarKereta.add(new KeretaEkonomi("K04",  "Mutiara Timur",    "SBY - MLG", 25));
        daftarKereta.add(new KeretaEkonomi("K05",  "Kertajaya",        "SBY - JKT", 60));
    }

    @Override
    public List<Kereta> findAll() {
        return new ArrayList<>(daftarKereta);
    }

    @Override
    public Optional<Kereta> findByKode(String kode) {
        return daftarKereta.stream()
                .filter(k -> k.getKode().equalsIgnoreCase(kode))
                .findFirst();
    }
}