package StaticFabric;

public class AppFactory {
    public static void main() {
        Figure square = ShapeFactory.ofSquare(5);
        Figure rectangle = ShapeFactory.ofRectangle(4,7);

        System.out.println("Квадрат: " + square.perimeter());
        System.out.println("Прямоугольник: " + rectangle.perimeter());

    }
}
