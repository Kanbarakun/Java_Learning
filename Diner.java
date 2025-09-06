import java.util.Scanner;
public class Diner {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double TotalAmount, PerPerson;
        int TotalDiners;

        System.out.print("Enter How much is your total Bill: $");
        TotalAmount = input.nextDouble();

        System.out.print("Enter How many diners: ");
        TotalDiners = input.nextInt();

        PerPerson = TotalAmount / TotalDiners;

        System.out.printf("Each Person must Pay: $%.2f", PerPerson);        
    }
    
}
