package library.Receipt;

import library.Model.FineReceipt;

public class PlainTextReceiptFormatter implements ReceiptFormatter {
    @Override
    public String format(FineReceipt r) {
        return "Struk Denda\n"
            + "Anggota : " + r.getMember().getName() + "\n"
            + "Buku    : " + r.getBook().getTitle() + "\n"
            + "Telat   : " + r.getLateDays() + " hari\n"
            + "Denda   : Rp" + r.getFineAmount();
    }
}