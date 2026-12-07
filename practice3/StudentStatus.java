import java.util.Scanner;
public class StudentStatus {
    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter age");
        int age = sc.nextInt();

        System.out.println("Are you a student?(true/false): ");
        boolean student = sc.nextBoolean();

        boolean eligible = (age >=18 && age<=25 && student) || age>=60;

        System.out.println("Eligible: " +eligible);

        sc.close();

    }
}
