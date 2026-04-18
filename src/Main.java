// Simulation
public class Main {
    public static void main(String[] args) {

        Library lib = new Library();

        while (true) {

            // Advance time
            lib.currentDay = lib.currentDay + 1;
            System.out.println("\n--- Day " + lib.currentDay + " ---");

            // simulate a random event
            int randomNumber = Rand.randomInt(0, 4); // could generate 0, 1, 2, or 3

            switch (randomNumber) {
                case 0:
                    int randomMember = Rand.randomInt(0, 20);
                    int randomBook = Rand.randomInt(0, 20);
                    if (lib.books[randomBook].isAvailable) {
                        lib.loans[lib.loanCount] = new Loan(lib.members[randomMember], lib.books[randomBook], lib.currentDay);
                        lib.loanCount = lib.loanCount + 1;
                        lib.books[randomBook].isAvailable = false;
                        System.out.println(lib.members[randomMember].name + " borrowed " + lib.books[randomBook].title);
                    }
                    break;

                case 1:
                    if (lib.loanCount > 0) {
                        int randomLoan = Rand.randomInt(0, lib.loanCount);
                        String returnedMemberName = lib.loans[randomLoan].member.name;
                        String returnedBookTitle = lib.loans[randomLoan].book.title;
                        int daysHeld = lib.currentDay - lib.loans[randomLoan].daysBorrowed;
                        lib.loans[randomLoan].book.isAvailable = true;
                        lib.loans[randomLoan] = lib.loans[lib.loanCount - 1];
                        lib.loanCount = lib.loanCount - 1;

                        if (daysHeld > 14) {
                            float fine = (daysHeld - 14) * 0.25f;
                            lib.loans[randomLoan].member.amountOwed = lib.loans[randomLoan].member.amountOwed + fine;
                            System.out.println(returnedMemberName + " returned " + returnedBookTitle + " and was fined $" + fine);
                        } else {
                            System.out.println(returnedMemberName + " returned " + returnedBookTitle);
                        }
                    }
                    break;

                case 2:
                    System.out.println("It's a quiet day at the library. Nothing happens");
                    break;

                case 3:
                    int payingMember = Rand.randomInt(0, 20);
                if (lib.members[payingMember].amountOwed > 0) {
                    lib.members[payingMember].amountOwed = 0;
                    System.out.println(lib.members[payingMember].name + " paid their fine.");
                }
                    break;


            }
            System.out.println("\n--- Active Loans ---");
            for (int i = 0; i < lib.loanCount; i++) {
                System.out.println(lib.loans[i].member.name + " has had " + lib.loans[i].book.title + " for " + (lib.currentDay - lib.loans[i].daysBorrowed) + " days");
            }
            System.out.println("\n--- Outstanding Fines ---");
            for (int i = 0; i < 20; i++) {
                if (lib.members[i].amountOwed > 0) {
                    System.out.println(lib.members[i].name + " has $" + lib.members[i].amountOwed + " in outstanding fines ");
                }
            }
            Input.waitForUserToPressEnter("Press Enter to simulate the next day.");
        }
    }
}