import java.util.Scanner;
public class Number {
    public static void main(){
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter First number: ");
    int num1 = sc.nextInt();
    System.out.println("Enter Second Number: ");
    int num2 = sc.nextInt();

    boolean result = num1 > 0 && num2>0;
    
    System.out.println("Both numbers are positive: " +result);
    sc.close();


    }
    
}
