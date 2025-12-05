import java.util.Scanner;
public class Comparator {
    public static void main(String[] args){

    Scanner input = new Scanner(System.in);

    System.out.print("Enter an integer : ");
    int firstNumber = input.nextInt();

    System.out.print("Enter an integer : ");
    int secondNumber = input.nextInt();

if (firstNumber == secondNumber){
    System.out.println("0");
}

if(firstNumber > secondNumber){
    System.out.println("1");
}
if (secondNumber > firstNumber){
    System.out.println("-1");

       }
    }

}



