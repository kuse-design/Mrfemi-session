import java.util.Scanner;

public class Validating {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
         System.out.print("Enter 1 or 2: ");
      
      int  input = scanner.nextInt();
        int inputNumber = 0;

        while (input != 1 && input != 2) {
            System.out.print("wrong input, Enter 1 or 2: ");
             break;

        }
           
        System.out.println("You entered: " + inputNumber);
    }
}

