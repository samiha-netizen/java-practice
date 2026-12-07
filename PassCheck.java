import java.util.Scanner;
public class PassCheck {
    public static void main(String[] args){
      Scanner sc = new Scanner(System.in);
      System.out.println("Enter marks:");
      int marks= sc.nextInt();
      boolean pass = marks >= 40;
      System.out.println("Pass condition: " +pass);
      sc.close();

    }
}
