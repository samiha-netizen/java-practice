import java.util.Scanner;
public class Age {
    public static void main(String[] args){

        Scanner sc= new Scanner(System.in);
        System.out.print("Enter person's age: ");
        int age= sc.nextInt();

        boolean result = age>=18 && age<=60;

        System.out.println("Eligible : " +result);
        sc.close();

    }
}
