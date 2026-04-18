// Represents the entire library system
public class Library {

    private int currentDay;
    private Book[] books;
    private Member[] members;
    private Loan[] loans;
    private int loanCount;

    public int getCurrentDay() {
        return currentDay;
    }

    public void advanceDay() {
        currentDay = currentDay + 1;
        System.out.println("\n--- Day " + currentDay + " ---");
    }

    public void borrowBook() {
        int randomMember = Rand.randomInt(0, 20);
        int randomBook   = Rand.randomInt(0, 20);
        if (books[randomBook].isAvailable()) {
            loans[loanCount] = new Loan(members[randomMember], books[randomBook], currentDay);
            loanCount = loanCount + 1;
            books[randomBook].setIsAvailable(false);
            System.out.println(members[randomMember].getName() + " borrowed " + books[randomBook].getTitle());
        }
    }

    public void returnBook() {
        if (loanCount > 0) {
            int randomLoan            = Rand.randomInt(0, loanCount);
            String returnedMemberName = loans[randomLoan].getMember().getName();
            String returnedBookTitle  = loans[randomLoan].getBook().getTitle();
            Member returnedMember     = loans[randomLoan].getMember();
            int daysHeld              = currentDay - loans[randomLoan].getDaysBorrowed();

            loans[randomLoan].getBook().setIsAvailable(true);
            loans[randomLoan] = loans[loanCount - 1];
            loanCount         = loanCount - 1;

            if (daysHeld > 14) {
                float fine = (daysHeld - 14) * 0.25f;
                returnedMember.setAmountOwed(returnedMember.getAmountOwed() + fine);
                System.out.println(returnedMemberName + " returned " + returnedBookTitle + " and was fined $" + fine);
            } else {
                System.out.println(returnedMemberName + " returned " + returnedBookTitle);
            }
        }
    }

    public void payFine() {
        int payingMember = Rand.randomInt(0, 20);
        if (members[payingMember].getAmountOwed() > 0) {
            members[payingMember].setAmountOwed(0);
            System.out.println(members[payingMember].getName() + " paid their fine.");
        }
    }

    public void quietDay() {
        System.out.println("It's a quiet day at the library. Nothing happens");
    }

    public void printStatus() {
        System.out.println("\n--- Active Loans ---");
        for (int i = 0; i < loanCount; i++) {
            System.out.println(loans[i].getMember().getName() + " has had " + loans[i].getBook().getTitle() + " for " + (currentDay - loans[i].getDaysBorrowed()) + " days");
        }
        System.out.println("\n--- Outstanding Fines ---");
        for (int i = 0; i < 20; i++) {
            if (members[i].getAmountOwed() > 0) {
                System.out.println(members[i].getName() + " has $" + members[i].getAmountOwed() + " in outstanding fines");
            }
        }
    }

    Library() {
        this.currentDay = 0;

        // Book list
        books = new Book[20];
        books[0]  = new Book("Animal Farm", "George Orwell");
        books[1]  = new Book("Crime and Punishment", "Fyodor Dostoyevsky");
        books[2]  = new Book("Catch-22", "Joseph Heller");
        books[3]  = new Book("Fahrenheit 451", "Ray Bradbury");
        books[4]  = new Book("Nineteen Eighty-Four", "George Orwell");
        books[5]  = new Book("Pride and Prejudice", "Jane Austen");
        books[6]  = new Book("To Kill a Mockingbird", "Harper Lee");
        books[7]  = new Book("Of Mice and Men", "John Steinbeck");
        books[8]  = new Book("Brave New World", "Aldous Huxley");
        books[9]  = new Book("The Catcher in the Rye", "J.D. Salinger");
        books[10] = new Book("Lord of the Flies", "William Golding");
        books[11] = new Book("The Alchemist", "Paulo Coelho");
        books[12] = new Book("The Odyssey", "Homer");
        books[13] = new Book("Frankenstein", "Mary Shelley");
        books[14] = new Book("Dracula", "Bram Stoker");
        books[15] = new Book("Meditations", "Marcus Aurelius");
        books[16] = new Book("The Art of War", "Sun Tzu");
        books[17] = new Book("All Quiet on the Western Front", "Erich Maria Remarque");
        books[18] = new Book("The Republic", "Plato");
        books[19] = new Book("The Picture of Dorian Gray", "Oscar Wilde");

        // Member list
        members = new Member[20];
        members[0]  = new Member("Walter White");
        members[1]  = new Member("Jesse Pinkman");
        members[2]  = new Member("Saul Goodman");
        members[3]  = new Member("Tony Soprano");
        members[4]  = new Member("Michael Scott");
        members[5]  = new Member("Harvey Specter");
        members[6]  = new Member("Mike Ross");
        members[7]  = new Member("Peter Griffin");
        members[8]  = new Member("Brian Griffin");
        members[9]  = new Member("Sal Vulcano");
        members[10] = new Member("Optimus Prime");
        members[11] = new Member("Bojack Horseman");
        members[12] = new Member("Hannibal Lecter");
        members[13] = new Member("Patrick Bateman");
        members[14] = new Member("Dexter Morgan");
        members[15] = new Member("Tyler Durden");
        members[16] = new Member("Travis Bickle");
        members[17] = new Member("Megatron");
        members[18] = new Member("Dio Brando");
        members[19] = new Member("Johnny Joestar");

        loans     = new Loan[50];
        loanCount = 0;
    }
}