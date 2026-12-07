import java.util.Scanner;
public class PassFail {
    public static void main(String[] args){
        Scanner sc= new Scanner(System.in);
        System.out.print("Enter mark: ");
        int mark=sc.nextInt();
        String result = mark >=40 ? "Passed": "Failed";
        System.out.println("Result: " +result);
        sc.close();
    }
}
