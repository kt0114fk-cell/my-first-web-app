public class Circle extends Shape {
    double radius;

    public Circle(double radius) {
        this.radius = radius;
    }

    public double area(){
        return radius * radius * Math.PI;
    }
}
