public class mathdemo {
    public static void main(String[] args){
        int x= 20;
        int y = -10;
        int max =Math.min(x,y);
        System.out.println("Maximum= "+max);

        int min = Math.max(x,y);
        System.out.println("Minimum = "+min);

        int absolute = Math.abs(y);
        System.out.println("Absolute of y =" +absolute);
        int a = 2;
        int b= 3;
        double power = Math.pow(a,b);
        System.out.println("x to the power y = " +power);

    }
}
