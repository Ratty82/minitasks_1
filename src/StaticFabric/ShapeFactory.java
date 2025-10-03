package StaticFabric;

public class ShapeFactory {
    private double side;
    private double w;
    private double h;

    private ShapeFactory(){
    }

    static Figure ofSquare(double side) {
        return new Figure(side,side);
    }

    static Figure ofRectangle(double w,double h) {
        return new Figure(w,h);
    }


}
