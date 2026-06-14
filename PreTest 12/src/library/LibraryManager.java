package library;

import library.Repository.BookRepository;
import library.Fine.FineCalculationStrategy;
import library.Receipt.ReceiptFormatter;

import library.Fine.StandardFineCalculator;
import library.Model.Book;
import library.Model.FineReceipt;
import library.Model.Loan;
import library.Model.Member;
import library.Receipt.TableReceiptFormatter;
import library.Repository.InMemoryBookRepository;
import library.Service.BorrowingService;
import java.time.LocalDate;
import java.util.List;

public class LibraryManager {
    private final BookRepository bookRepository;
    private final BorrowingService borrowingService;
    private final FineCalculationStrategy fineCalculator;
    private final ReceiptFormatter receiptFormatter;

    public LibraryManager(BookRepository bookRepository,
                          BorrowingService borrowingService,
                          FineCalculationStrategy fineCalculator,
                          ReceiptFormatter receiptFormatter) {
        this.bookRepository = bookRepository;
        this.borrowingService = borrowingService;
        this.fineCalculator = fineCalculator;
        this.receiptFormatter = receiptFormatter;
    }

    public List<Book> searchBooks(String title) {
        return bookRepository.searchByTitle(title);
    }

    public Loan borrow(Member member, Book book, LocalDate loanDate, int loanDays) {
        return borrowingService.borrow(member, book, loanDate, loanDays);
    }

    public String returnAndPrintReceipt(Loan loan, LocalDate returnDate) {
        FineReceipt fineReceipt = fineCalculator.calculateFine(loan, returnDate);
        return receiptFormatter.formatReceipt(loan, fineReceipt, returnDate);
    }
}