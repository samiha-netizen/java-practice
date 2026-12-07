import java.util.Scanner;
public class NumberChecking {
    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter number: ");
        int num = sc.nextInt();

        boolean result= num==5 || num==10 || num==15;

        System.out.println("Number is 5,10 or 15: " +result);
        sc.close();

    }
}
