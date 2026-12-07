import java.util.Scanner;
public class PositiveNegative {
    public static void main(String[] args){
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter a number: ");
        int a = sc.nextInt();

        String result= a>=0 ? "Positive" : "Negative";
        System.out.println("Number is : " +result);
        sc.close();
    }
}
