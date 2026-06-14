package library.Service;

import library.Model.Book;
import library.Model.Loan;
import library.Model.Member;
import java.time.LocalDate;

public class BorrowingService {
    public Loan borrowBook(Member member, Book book, LocalDate borrowDate, int loanDays) {
        LocalDate dueDate = borrowDate.plusDays(loanDays);
        return new Loan(book, member, borrowDate, dueDate);
    }

    public void returnBook(Loan loan, LocalDate returnDate) {
        loan.setReturnDate(returnDate);
    }
}