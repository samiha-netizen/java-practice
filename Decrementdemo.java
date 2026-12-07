import java.util.Scanner;
public class Decrementdemo {
    public static void main(String[] args){
   
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a Number: ");
        int number = sc.nextInt();
        number--;
        System.out.println("After decrement: " +number);
        sc.close();

    }
    
}
