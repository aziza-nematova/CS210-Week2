import java.util.Scanner;

public class CompoundInterest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double balance = 1000.0;
        double rate = 0.05;

        System.out.print("Enter number of years: ");
        int years = sc.nextInt();

        for (int i = 1; i <= years; i++) {
            balance = balance + (balance * rate);
            System.out.printf("Year %d: $%.2f%n", i, balance);
        }

    }
}