package library.Fine;

import library.Model.Loan;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class StandardFineCalculator implements FineCalculationStrategy {
    private final long finePerDay;

    public StandardFineCalculator(long finePerDay) {
        this.finePerDay = finePerDay;
    }

    @Override
    public long calculateFine(Loan loan, LocalDate returnDate) {
        if (returnDate == null || !returnDate.isAfter(loan.getDueDate())) {
            return 0L;
        }
        long lateDays = ChronoUnit.DAYS.between(loan.getDueDate(), returnDate);
        return lateDays * finePerDay;
    }
}