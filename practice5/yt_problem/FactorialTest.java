class  Factorial{
    int fact(int n){
        if(n ==1)
            return 1;
        else
            return n*fact(n-1);
    }
}

public class FactorialTest {
    public static void main(String[] args) {
        Factorial ob =new Factorial();
       int result = ob.fact(5);
      System.out.println("Factorial of 5: "+result);
      result = ob.fact(4);
      System.out.println("Factorial od 4: "+result);
    }
}
