import java.util.Scanner;

public class Palindrome {
     public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int num = 0, r,temp,sum=0;
        System.out.print("Enter any number: ");
        num = input.nextInt();

        temp = num;
        while(temp !=0){
            r = temp%10;
            sum = sum * 10 + r;
            temp = temp/10;
        }
        if(num == sum){
            System.out.print("Palindrome");
        }else{
            System.out.print("Not palindrome");
        }
       
        input.close();
    }
}
