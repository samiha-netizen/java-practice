import java.util.Scanner;
public class Marks {
    public static void main(String[] args){
    
        Scanner sc = new Scanner(System.in);

       System.out.println("Enter mark: ");
       int mark = sc.nextInt();
       
       boolean result = mark>= 40 && mark<= 100;

       System.out.println("Passed: " +result);
       sc.close();

    }
}
