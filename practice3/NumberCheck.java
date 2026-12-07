//Take a number and check whether it is either 10 or 20.
import java.util.Scanner;

public class NumberCheck {
  public static void main(String[] args){
    Scanner sc = new Scanner(System.in);

    System.out.println("Enter a Number: ");
    int number = sc.nextInt();

    boolean result = number ==20 || number ==10;

    System.out.println("Number is 10 or 20: " +result);
    sc.close();

  }    
}
