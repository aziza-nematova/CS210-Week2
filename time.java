import java.util.Scanner;

public class time {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Seconds: ");
        Integer second = input.nextInt();
        Integer hours = second/3600;
        Integer minutes = (second - hours*3600)/60;
        Integer seconds = second - (hours*3600 + minutes*60);
        System.out.println(hours +" hours, " + minutes + "minutes, "+ seconds + "seconds");


    }
}
