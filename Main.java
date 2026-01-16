import java.util.Scanner;
public class Main{
    public static void main(String[] args) {
        Scanner userInput = new Scanner(System.in);
        
        String name = "Bjorn";

        int age = 1254;

        char theCharacter = 'q';

        double interestRate = 187.02;

        System.out.println(name + " " + age + " " + theCharacter + " " + interestRate);

        System.out.println("Enter your name: ");

        String theName = userInput.nextLine();

        System.out.println("Enter your age: ");

        int theAge = userInput.nextInt();

        int blinks = 200;
        int minutes = 7;
        double blinksPerMinute = (double)blinks/minutes;

        double accountBalance = userInput.nextDouble();
        double roundedNumber = Math.round(accountBalance * 100.0) / 100.0;
    }
}