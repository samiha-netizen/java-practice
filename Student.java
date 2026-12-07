import java.util.Scanner;

public class Student {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Student Id: ");
        int id = sc.nextInt();
        sc.nextLine();
        
        System.out.println("Department name: ");
        String dept = sc.nextLine();

        System.out.println("Enter your CGPA: ");
        double cgpa = sc.nextDouble();

        System.out.println("\n----------Student Information--------");
        System.out.println("Name: " + name);
        System.out.println("Department: " + dept);
        System.out.println("ID: " + id);
        System.out.println("CGPA: " + cgpa);
        sc.close();

    }
}
