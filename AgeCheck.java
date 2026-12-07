import java.util.Scanner;
public class AgeCheck {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter age: ");
        int age = sc.nextInt();

        boolean result = age>=18 && age <=60;

        System.out.println("Age is between 18 and 60: " +result);
        sc.close();
    }

    
}
