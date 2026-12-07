import java.util.Scanner;
public class StudentResult {
    public static void main(String[] args){
      Scanner sc= new Scanner(System.in);
      System.out.println("Enter mark: ");
      int mark= sc.nextInt();

      if(mark >= 40){
        if(mark >=80){
            System.out.println("Passed with distinction");

        }
        else{
            System.out.println("Passed");
        }
      }
      else{
        System.out.println("Failed");
      }
      sc.close();

    }
}
