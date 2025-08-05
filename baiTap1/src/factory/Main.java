package factory;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        ShapeFactory factory = new ShapeFactory();

        Shape circle = factory.getShape("Circle");
        circle.draw();
        Shape rectangle = factory.getShape("Rectangle");
        rectangle.draw();
        Shape square = factory.getShape("Square");
        square.draw();

    }
}