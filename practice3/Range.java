import java.util.Scanner;
public class Range {
    public static void main(String[] args){

        Scanner sc= new Scanner(System.in);

        System.out.println("Enter number: ");
        int num = sc.nextInt();

        boolean result= num>=1 && num<=100;

        System.out.println("Outside range: "+!result);
        sc.close();
    }
    
}
