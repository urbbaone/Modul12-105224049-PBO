package library.Model;

public class FineReceipt {
    private final Member member;
    private final Book book;
    private final long lateDays;
    private final long fineAmount;

    public FineReceipt(Member member, Book book, long lateDays, long fineAmount) {
        this.member = member;
        this.book = book;
        this.lateDays = lateDays;
        this.fineAmount = fineAmount;
    }

    public Member getMember() { return member; }
    public Book getBook() { return book; }
    public long getLateDays() { return lateDays; }
    public long getFineAmount() { return fineAmount; }
}