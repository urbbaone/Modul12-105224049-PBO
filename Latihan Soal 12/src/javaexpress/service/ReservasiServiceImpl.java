package javaexpress.service;

import javaexpress.exception.RuteTidakDitemukanException;
import javaexpress.exception.TiketHabisException;
import javaexpress.model.Kereta;
import javaexpress.repository.KeretaRepository;
import javaexpress.validator.NikValidator;

public class ReservasiServiceImpl implements ReservasiService {
    private final KeretaRepository repository;
    private final NikValidator nikValidator;

    public ReservasiServiceImpl(KeretaRepository repository, NikValidator nikValidator) {
        this.repository = repository;
        this.nikValidator = nikValidator;
    }

    @Override
    public void pesanTiket(String kodeKereta, String nik, String namaPenumpang, int jumlah)
            throws RuteTidakDitemukanException, TiketHabisException {

        // delegasi validasi NIK
        nikValidator.validate(nik);

        // cari kereta via repository
        Kereta kereta = repository.findByKode(kodeKereta)
                .orElseThrow(() -> new RuteTidakDitemukanException(
                    "Kereta dengan kode '" + kodeKereta + "' tidak ditemukan."));

        // cek kursi
        if (jumlah > kereta.getSisaKursi()) {
            throw new TiketHabisException(
                "Maaf, kursi tidak mencukupi untuk " + kereta.getNama() + ". " +
                "Dipesan: " + jumlah + ", sisa: " + kereta.getSisaKursi() + ".",
                kereta.getNama(),
                kereta.getSisaKursi());
        }

        kereta.kurangiKursi(jumlah);
    }
}