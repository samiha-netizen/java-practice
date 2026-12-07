//Take a boolean value and print its opposite.
 import java.util.Scanner;
public class NotOperator {
    public static void main(String[] args){
        
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter true or false: ");
        boolean value = sc.nextBoolean();

        System.out.println("Original value: " +value);
        System.out.println("Opposite value: " +!value);
        sc.close();;
    
   
    }
}
