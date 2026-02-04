import java.util.Scanner;

public class shipping {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("How many kilos? ");
        Double kg = input.nextDouble();  
        if (kg<2) {
            System.out.println("Shipping Cost: $5.00");
        } else if (kg< 10){
            System.out.println("Shipping Cost: $10.00");
        } else {
            System.out.println("Shipping Cost: " + (10.00+ 2.00*(kg-10)));

        }
    }
}
