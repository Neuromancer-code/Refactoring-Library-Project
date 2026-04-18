// Simulation
public class Main {
    public static void main(String[] args) {

        Library lib = new Library();

        while (true) {

            // Advance time
            lib.advanceDay();

            // Simulate a random event
            int randomNumber = Rand.randomInt(0, 4);

            switch (randomNumber) {
                case 0:
                    lib.borrowBook();
                    break;
                case 1:
                    lib.returnBook();
                    break;
                case 2:
                    lib.quietDay();
                    break;
                case 3:
                    lib.payFine();
                    break;
            }

            lib.printStatus();
            Input.waitForUserToPressEnter("Press Enter to simulate the next day.");
        }
    }
}