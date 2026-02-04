import java.util.Scanner;

public class atm {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int correctPIN = 1234;
        int attempts = 0;
        int maxAttempts = 3;

        while (attempts < maxAttempts) {
            System.out.print("Enter PIN: ");
            int pin = sc.nextInt();

            if (pin == correctPIN) {
                System.out.println("Access Granted");
                sc.close();
                return;
            } else {
                attempts++;
                if (attempts < maxAttempts) {
                    System.out.println("Try again");
                }
            }
        }

        System.out.println("Account Locked");
        }
}