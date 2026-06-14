package javaexpress.repository;

import javaexpress.model.Kereta;
import java.util.List;
import java.util.Optional;

/**
 * I — interface kecil & fokus.
 * D — service bergantung pada abstraksi ini, bukan implementasi konkrit.
 */
public interface KeretaRepository {
    List<Kereta> findAll();
    Optional<Kereta> findByKode(String kode);
}