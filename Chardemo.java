import java.util.Scanner ;
public class Chardemo {
 public static void main(String[] args){
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter grade: ");
    char grade = sc.next().charAt(0);
    System.out.println("Grade= " +grade);
 }
    
}
