import java.util.Scanner;
public class Arith2 {
    public static void main(String[] args){

    Scanner sc = new Scanner(System.in);

    System.out.println("Enter first number: ");
    int a = sc.nextInt();

    System.out.println("Enter second Number");
    int b = sc.nextInt();

    System.out.println("Sum = " +(a+b));
    System.out.println("Difference= " +(a-b));
    System.out.println("Quotient = "+(a/b));
    System.out.println("Remainder = "+(a%b));

    sc.close();


    }
    
}
