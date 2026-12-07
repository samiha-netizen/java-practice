import java.util.Scanner;
public class Age2 {
    public static void main(String[] args){

        Scanner sc= new Scanner(System.in);

        System.out.println("Enter Person's Age: ");
        int age= sc.nextInt();

        boolean result= age<12 || age>60;

        System.out.println("Discount Eligible: " +result);
        sc.close();

    }
}
