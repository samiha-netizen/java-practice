import java.util.Scanner;

public class AddAssign {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a number: ");
        int num = sc.nextInt();
        num += 10;
        System.out.println("After adding 10: " + num);
        sc.close();

    }
}
