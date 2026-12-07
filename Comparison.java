import java.util.Scanner;
public class Comparison {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter First Number: ");
        int a = sc.nextInt();
        System.out.println("Enter Second Number: ");
        int b = sc.nextInt();

        boolean greater = a>b;

        System.out.println(a+ " is greater than " +b+ ":" +(a>b));


    }
}
