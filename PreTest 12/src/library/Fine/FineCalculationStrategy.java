package library.Fine;

import library.Model.Loan;
import java.time.LocalDate;

public interface FineCalculationStrategy {
    long calculateFine(Loan loan, LocalDate returnDate);
}