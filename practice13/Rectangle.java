public class Rectangle extends Shape {
    double height;
    double width;

    public Rectangle(double height,double width) {
        this.height = height;
        this.width = width;
    }

    public double area(){
        return height * width;
        
    }

    public void print(){
        System.out.println("面積: "+ area());
    }

    public void print(String unit){
        System.out.println("面積: " + area() + unit);
    }
}
