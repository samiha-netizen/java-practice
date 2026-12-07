public class B extends A {
    //display
    void display(){
        super.display();
        System.out.println("Inside B class: ");


    }
    public static void main(String[] args) {
       B ob = new B();
       ob.display();
    }
    
}
