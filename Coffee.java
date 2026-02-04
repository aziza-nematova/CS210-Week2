import java.util.Scanner;

public class Coffee{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.print("How many cappucinos? ");
        Double capp = input.nextDouble();
        System.out.print("How many muffins? ");
        Double muff = input.nextDouble();
        Double sum = (capp*4.50+muff*3.00)*1.08+5.00;
        System.out.printf("Grand Total: %.2f%n", sum);
    }
}