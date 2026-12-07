//Take two integers and find the larger number using the ternary operator.
import java.util.Scanner ;
public class Maximum {
    public static void main(String[] args){
        Scanner sc= new Scanner(System.in);
            System.out.println("Enter first number: ");
            int a = sc.nextInt();
            System.out.println("Enter Second Number: ");
            int b= sc.nextInt();

            int max = a > b ? a:b;
            System.out.println("Maximum: "+max);
            sc.close();
    }
}
