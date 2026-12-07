import java.util.Scanner;
public class Incrementdemo {
  public static void main(String[] args){
    Scanner sc = new Scanner(System.in);

    System.out.println("Enter a number: ");
    int number = sc.nextInt();
     number++;
     System.out.println("After increment: "+number);
     sc.close(); 

  }    
}
