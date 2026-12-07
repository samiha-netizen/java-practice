class AddDemo{
    void add(int... num){
        int sum = 0;
        for (int x : num) {
            sum = sum +x;
            
        }
        System.out.println(sum);
    } 
}


public class Addtest {
    public static void main(String[] args) {
        AddDemo ob = new AddDemo();
        ob.add(10,20);
        ob.add(10,20,30);
        ob.add(10,20,30,40);
        
    }
}
