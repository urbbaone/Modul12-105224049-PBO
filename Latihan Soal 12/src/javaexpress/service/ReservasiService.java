package javaexpress.service;

import javaexpress.exception.RuteTidakDitemukanException;
import javaexpress.exception.TiketHabisException;

public interface ReservasiService {
    void pesanTiket(String kodeKereta, String nik, String namaPenumpang, int jumlah)
            throws RuteTidakDitemukanException, TiketHabisException;
}