import java.util.Scanner;
public class While {

    public static void main(String[] args) {
        Scanner input = new Scanner (System.in);
        double volt, power; 
        int current, choice;

        do {
            System.out.println("Battery Volt");
            System.out.println("[1] 12v (12.8v)");
            System.out.println("[2] 24v (25.6v)");
            System.out.print("Choose Volt:");
            choice = input.nextInt();

            if (choice == 1) {
                System.out.println("Your battery is 12v (12.8v)");
                volt = 12.8;
            }
            else if(choice == 2){
                System.out.println("Your battery is 24v (25.6v)");
                volt = 25.6;
            }
            else{
                System.out.println("Invalid Input");
                volt = 12.8;
            }

            do { 
                System.out.println("Battery Current");
                System.out.println("[1] 50Ah");
                System.out.println("[2] 100Ah");
                System.out.print("Choose Current:");
                choice = input.nextInt();

                if (choice == 1) {
                System.out.println("Your current is 50Ah");
                current = 50;
                break;
            }
            else if(choice == 2){
                System.out.println("Your current is 100Ah");
                current = 100;
                break;
            }
            else{
                System.out.println("Invalid Input");
                current = 0;
                break;
            }

            } while (true);

            power = volt * current;
            System.out.printf("Result: %.2f (v) * %d(Ah) = %.2f (W)", volt, current, power);



            System.out.println("\nDo you want to continue?: (Y/N)");
            char choice2 = input.next().charAt(0);
            if (choice2 == 'N' || choice2 == 'n'){
                System.out.println("Thank you for using our program");
                break;
            }
            else if (choice2 == 'Y' || choice2 == 'y'){
                System.out.println("Restarting the program...");
            }
            else{
                System.out.println("Invalid Input, Restarting the program...");
                break;
            }
        }
        while(true);
        
    }
    
}
