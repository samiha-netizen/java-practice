import java.util.Scanner;
public class Assign2 {
    public static void main(String[] args){

        Scanner sc= new Scanner(System.in);
        System.out.println("Enter an integer: ");
        int num = sc.nextInt();

        int add = num;
        int subtract = num;
        int multiply = num;
        int divide = num;

        add +=10;
        System.out.println("After adding 10: " +add);

        subtract -=5;
        System.out.println("After subtract 5: " +subtract);

        multiply *=2;
        System.out.println("After multiply by 3: " +multiply);

        divide /=3;
        System.out.println("After divide by 3: "+divide);

        sc.close();

    }
}
