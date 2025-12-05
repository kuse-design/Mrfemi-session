import java.util.Scanner;

public class LargestNumber {
    public static void main(String... args) {

        Scanner input = new Scanner(System.in);
        int userInput;
        int largest = 0;

        for (int counter = 0; counter < 10; counter++) {
            System.out.print("Enter an integer: ");
            userInput = input.nextInt();

            if (userInput > largest) {
                largest = userInput;
            }
        }

        System.out.println("Largest is: " + largest);
    }
}










