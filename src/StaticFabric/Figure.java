package StaticFabric;

public class Figure {
    private final double w;
    private final double h;

    public Figure(double side1, double side2) {
        this.w = side1;
        this.h = side2;
    }

    public double perimeter(){
        return w*h;
    }
}
