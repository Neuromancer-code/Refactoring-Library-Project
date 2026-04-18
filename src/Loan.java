public class Loan {

    Member member;
    Book book;
    int daysBorrowed;

    Loan(Member member, Book book, int daysBorrowed){
        this.member = member;
        this.book = book;
        this.daysBorrowed = daysBorrowed;
    }
}
