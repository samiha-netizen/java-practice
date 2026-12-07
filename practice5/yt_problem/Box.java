public class Box{

    double height, width, depth;
    Box(double h, double w, double d){
        height = h;
        width = w;
        depth = d;
    }
    void displayVol(){
        double Vol = height*width*depth;
        System.out.println("The Volume is: "+Vol);
    }
}