import java.util.Scanner;
public class Login {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        String correctUsername = "admin";
        String correctPassword= "1234";
        System.out.print("Enter username: ");
        String username= sc.nextLine();
        System.out.print("Enter password: ");
        String password = sc.nextLine();
        if(username.equals(correctUsername)) {
            if (password.equals(correctPassword)){ 
            System.out.println("Login successful.");
            }
            else{
                System.out.println("Incorrect password");
            }
        }
        else{
            System.out.println("Incorrect username.");
        }
        sc.close();
    }
}
    

