import java.util.Scanner;
public class While2 {
    public static void main(String[] args) {
        Scanner input = new Scanner (System.in);
        double volt, power;
        int current;

        do { 
            System.out.println("Battery Volt");
            System.out.print("Enter your battery voltage: ");
            volt = input.nextDouble();
            System.out.printf("Your battery voltage is " + volt + "v");

            System.out.println("\nBattery Current");
            System.out.print("Enter your battery current:");
            current = input.nextInt();
            System.out.println("Your battery current is " + current + "Ah");

            power = volt * current;
            System.out.printf("Result: %.2f (v) * %d(Ah) = %.2f (W)", volt, current, power);
            
            System.out.println("\nDo you want to continue?: (Y/N)");
            char choice = input.next().charAt(0);
            
            if (choice == 'N' || choice == 'n'){
                System.out.println("Thank you for using the program.");
                break;
            }

        } while (true);
    }
}
