public class Loan {

    private Member member;
    private Book book;
    private int daysBorrowed;

    public Member getMember() {
        return member;
    }
    public Book getBook() {
        return book;
    }
    public int getDaysBorrowed() {
        return daysBorrowed;
    }

    Loan(Member member, Book book, int daysBorrowed) {
        this.member       = member;
        this.book         = book;
        this.daysBorrowed = daysBorrowed;
    }
}