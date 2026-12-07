public class BoxVolume {
    public static void main(String[] args) {
        Box box1 = new Box(10, 10, 10);
        Box box2 = new Box(20, 30, 10);
        System.out.println("First box: ");
        box1.displayVol();;
        System.out.println("Second box: ");
        box2.displayVol();
    }
}
