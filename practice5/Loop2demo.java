import java.util.Scanner;

public class Loop2demo {
    public static void main(String[] args) {
        
    Scanner input = new Scanner(System.in);
    int sum = 0;
    int m,n;
    System.out.println("Enter initial number:");
    m = input.nextInt();
    System.out.println("Enter final number: ");
    n = input.nextInt();
    for (int i = m; i<=n; i++){
        if( i%2 ==0)
        sum = sum + i;
    }
    System.out.println("The sum is: " +sum);
     input.close();
  }
 
    
}
