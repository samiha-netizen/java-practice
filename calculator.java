import java.util.Scanner;

public class calculator {
    public static void main(String[] args){
    Scanner sc= new Scanner(System.in);

    System.out.println("Enter First Integer: ");
    int a = sc.nextInt();
    System.out.println("Enter Second Integer: ");
    int b = sc.nextInt();
    System.out.println("Addition: " +(a+b));
    System.out.println("Subtraction = " +(a-b));
    System.out.println("Multiplication = "+(a*b));
    System.out.println("Division = " +(a/b));
    System.out.println("Modulus = " +(a%b));

    a++;

    System.out.println("After increment= "+a);

    b--;

    System.out.println("After decrement = " +b);

    }
    
}
