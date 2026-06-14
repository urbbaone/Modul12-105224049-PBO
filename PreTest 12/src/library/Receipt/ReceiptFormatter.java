package library.Receipt;

import library.Model.FineReceipt;

public interface ReceiptFormatter {
    String format(FineReceipt receipt);
}