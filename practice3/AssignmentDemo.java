import java.util.Scanner;
public class AssignmentDemo {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        num +=5;
        System.out.println("After +=5: "+5);

        num -=3;
        System.out.println("After -=3: " +num);

        num *=2;
        System.out.println("After *=2: " +num);

        num /=4;
        System.out.println("After /=4: "+num);

        num %=3;
        System.out.println("After %=3: " +num);

        sc.close();
    }
}
