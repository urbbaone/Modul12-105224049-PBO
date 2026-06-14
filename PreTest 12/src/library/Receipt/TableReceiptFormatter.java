package library.Receipt;

import library.Model.FineReceipt;

public class TableReceiptFormatter implements ReceiptFormatter {
    @Override
    public String format(FineReceipt r) {
        StringBuilder sb = new StringBuilder();
        sb.append("+-----------+--------------------------+\n");
        sb.append(String.format("| %-9s | %-24s |\n", "Anggota", r.getMember().getName()));
        sb.append(String.format("| %-9s | %-24s |\n", "Buku", r.getBook().getTitle()));
        sb.append(String.format("| %-9s | %-24s |\n", "Telat", r.getLateDays() + " hari"));
        sb.append(String.format("| %-9s | %-24s |\n", "Denda", "Rp" + r.getFineAmount()));
        sb.append("+-----------+--------------------------+");
        return sb.toString();
    }
}