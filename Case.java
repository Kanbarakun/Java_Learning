import java.util.Scanner;
public class Case {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double volt, power; int current, choice;

        do {
        
        System.out.println("Battery Volt");
        System.out.println("[1] 12v (12.8v)");
        System.out.println("[2] 24v (25.6v)");
        System.out.print("Choose Volt: ");
        choice = input.nextInt();
        
        switch (choice){
            case 1:
                System.out.println("[1] 12v (12.8v) ");
                volt = 12.8;
                break;
            case 2:
                System.out.println("[2] 24v (25.6v)");
                volt = 25.6;
                break;
            default:
            System.out.println("Invalid Input");
                volt = 12.8;
                break;
        }

        do {
        System.out.println("Battery Current");
        System.out.println("[1] 50Ah");
        System.out.println("[2] 100Ah");
        System.out.printf("CHOOSE CURRENT: ");
        choice = input.nextInt();

        switch(choice) {
            case 1:
                System.out.println("Your battery has 50Ah");
                current = 50;
                break;
            case 2:
                System.out.println("Your battery has 100Ah");
                current = 100;
                break;
            default:
                System.out.println("Invalid Input");
                current = 0;
                break;
        }

        power = volt * current;
        System.out.printf("Result: %.2f (v) * %d(Ah) = %.2f (W)", volt, current, power);

        }while(true);

        System.out.println("\nDo you want to continue?: (Y/N)");
        char choice2 = input.next().charAt(0);

        if (choice2 == 'N' || choice2 == 'n'){
            System.out.println("Thank you for using the program!");
            break;
        }

        }while(true);
    }
}
