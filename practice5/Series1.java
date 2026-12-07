import java.util.Scanner;
public class Series1 {
    public static void main(String[] args){
        int n, sum=0;
        Scanner input = new Scanner(System.in);
        System.out.println("Enter the last number: ");
        n = input.nextInt();

        for(int i = 1; i<=n ; i++){
            System.out.println(i+" ");
            sum = sum+i;
        }
        System.out.println("Sum =" +sum);
        input.close();

    }
    
}
