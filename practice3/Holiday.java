
import java.util.Scanner;

public class Holiday {
    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);
        
        System.out.println("Enter day number: ");
        int day = sc.nextInt();

        boolean result = day==5 || day ==6;

        System.out.println("Holiday: " +result);

        sc.close();
    }
}
