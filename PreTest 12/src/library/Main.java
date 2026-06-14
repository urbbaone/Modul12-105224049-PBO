package library;

import library.Fine.StandardFineCalculator;
import library.Model.Book;
import library.Model.Loan;
import library.Model.Member;
import library.Receipt.TableReceiptFormatter;
import library.Repository.InMemoryBookRepository;
import library.Service.BorrowingService;
import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        InMemoryBookRepository repo = new InMemoryBookRepository();
        repo.add(new Book("B1", "Pemrograman Java", "wisnu"));

        LibraryManager manager = new LibraryManager(
            repo,
            new BorrowingService(),
            new StandardFineCalculator(1000), // Rp1.000 / hari
            new TableReceiptFormatter()
        );

        Member member = new Member("M1", "ical");
        Book book = repo.searchByTitle("Java").get(0);
        Loan loan = manager.borrow(member, book, LocalDate.of(2026, 6, 1), 7);

        String struk = manager.returnAndPrintReceipt(loan, LocalDate.of(2026, 6, 12));
        System.out.println(struk);
    }
}