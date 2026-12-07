//Take two integers a and b. Store their sum back into a using +=.
import java.util.Scanner;
public class Assign {
    public static void main(String[] args){

        Scanner sc= new Scanner(System.in);
        System.out.print("Enter a: ");
        int a = sc.nextInt();
        System.out.print("Enter b: ");
        int b = sc.nextInt();

        a +=b;
        System.out.println("New value of a: " +a);
        sc.close();


    }
}
