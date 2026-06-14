package javaexpress.exception;

public class TiketHabisException extends Exception {
    private final String namaKereta;
    private final int sisaKursi;

    public TiketHabisException(String msg, String namaKereta, int sisaKursi) {
        super(msg);
        this.namaKereta = namaKereta;
        this.sisaKursi = sisaKursi;
    }

    public String getNamaKereta() { return namaKereta; }
    public int getSisaKursi()     { return sisaKursi; }
}