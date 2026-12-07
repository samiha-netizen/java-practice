import java.util.Scanner;
public class NumberCheck2 {
    public static void main(String[] args){
    
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a number: ");
        int num = sc.nextInt();

        boolean result = num >0 && num <100;

        System.out.println("Number is between 0 and 100: " +result);
        sc.close();

    }
}
