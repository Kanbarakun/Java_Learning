import java.util.Scanner;
public class ForLoopVersion {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double volt, power;
        int current, choice;

        // Main program loop
        for (;;) {
            // Volt selection loop
            for (boolean validVolt = false; !validVolt; ) {
                System.out.println("Battery Volt");
                System.out.println("[1] 12v (12.8v)");
                System.out.println("[2] 24v (25.6v)");
                System.out.print("Choose Volt:");
                choice = input.nextInt();

                if (choice == 1) {
                    System.out.println("Your battery is 12v (12.8v)");
                    volt = 12.8;
                    validVolt = true;
                } else if (choice == 2) {
                    System.out.println("Your battery is 24v (25.6v)");
                    volt = 25.6;
                    validVolt = true;
                } else {
                    System.out.println("Invalid Input");
                }
            }

            // Current selection loop
            for (boolean validCurrent = false; !validCurrent; ) {
                System.out.println("Battery Current");
                System.out.println("[1] 50Ah");
                System.out.println("[2] 100Ah");
                System.out.print("Choose Current:");
                choice = input.nextInt();

                if (choice == 1) {
                    System.out.println("Your current is 50Ah");
                    current = 50;
                    validCurrent = true;
                } else if (choice == 2) {
                    System.out.println("Your current is 100Ah");
                    current = 100;
                    validCurrent = true;
                } else {
                    System.out.println("Invalid Input");
                }
            }

            power = volt * current;
            System.out.printf("Result: %.2f (v) * %d(Ah) = %.2f (W)%n", volt, current, power);

            // Continue or exit loop
            for (boolean validChoice = false; !validChoice; ) {
                System.out.println("\nDo you want to continue?: (Y/N)");
                char choice2 = input.next().charAt(0);
                
                if (choice2 == 'N' || choice2 == 'n') {
                    System.out.println("Thank you for using our program");
                    input.close();
                    return; // Exit the program
                } else if (choice2 == 'Y' || choice2 == 'y') {
                    System.out.println("Restarting the program...");
                    validChoice = true;
                } else {
                    System.out.println("Invalid Input, Restarting the program...");
                    validChoice = true;
                }
            }
        }
    }
}