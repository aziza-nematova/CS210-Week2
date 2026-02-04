import java.util.Scanner;

public class Movie {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
            System.out.println("Enter your age: ");
            Integer age = input.nextInt();
            if (age>=0 && age < 12){
                    System.out.println("Price: $7");
                } else if (age>=13 && age<18 || age >= 65){
                    System.out.println("Price: $10");
                } else if (age>=18 && age<=64){
                        System.out.println("Price: $15");
                }
        }


    }

