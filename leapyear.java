import java.util.Scanner;

public class leapyear {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Year:  ");
        Integer year = input.nextInt();
        if (year%400==0){
            System.out.println("Leap Year");
        } else if ((year%4 == 0) && (year %100 != 0)){
            System.out.println("Leap Year");
        } else {
            System.out.println("Not A Leap Year");
        }
    }
}
