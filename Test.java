import java.util.Scanner;
class Test {
    public static void main(String[] args) {      
    Scanner Input = new Scanner(System.in);
    double volt, power; int current, choice;

    System.out.println("BATTERY VOLT0");
    System.out.println("[1] 12v (12.8v)");
    System.out.println("[2] 12v (25.6v)");
    System.out.printf("Choose Volt: ");
    choice = Input.nextInt();

    if (choice == 1) {
        System.out.println("Your battery is 12v (12.8v)");
        volt = 12.8;
    }
    else if (choice == 2){
        System.out.println("Your battery is 24v (25.6v)");
        volt = 25.6;
    }
    else{
        System.out.println("Invalid Input");
        volt = 12.8;
    }

    System.out.println("Battery Current");
    System.out.println("[1] 50Ah");
    System.out.println("[2] 100Ah");
    System.out.print("CHOOSE CURRENT: ");
    choice = Input.nextInt();

    if (choice == 1) {
        System.out.printf("Your battery has 50Ah");
        current = 50;
    }
    else if (choice == 2){
        System.out.printf("Your battery has 100Ah");
        current = 100;
    }
    else {
        System.out.println("Invalid Input");
        current = 0;
    }

    power = volt * current;
    System.out.printf("Result: %.2f (v) * %d(Ah) = %.2f (W)", volt, current, power);

    
     
    }
}