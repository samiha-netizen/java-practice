

public class Check {
 
   static double deposit(double balance, double amount) {
        return balance + amount;
    }

    static double withdraw(double balance, double amount) {
        return balance - amount;
    }

    public static void main(String[] args) {

        double balance_1 = 1000;
        double balance_2 = 500;

        balance_1 = deposit(balance_1, 300);
        balance_2 = withdraw(balance_2, 200);

        System.out.println("Wallet 1 balance: " + balance_1);
        System.out.println("Wallet 2 balance: " + balance_2);
    }
   
}

