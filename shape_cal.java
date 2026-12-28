
    class shapes{
    void calculatearea(){
        System.out.println("Area");
    }
}
class Circle extends shapes{
    double r;
    Circle(double r){
        this.r = r;
    }
    @Override
    void calculatearea(){
        System.out.println("Circle Area:" + (3.14*r*r));
    }
}
class Rectangle extends shapes{
    double l,b;
    Rectangle(double l, double b){
        this.l = l;
        this.b = b;
    }
    @Override
    void calculatearea(){
        System.out.println("Rectangle Area:" + (l*b));
    }
}
class Triangle extends shapes{
    double b,h;
    Triangle (double b , double h){
        this.b = b;
        this.h = h;
    }
    @Override
    void calculatearea(){
        System.out.println("Triangle Area:" + (1/2*b*h));
    }
}
public class shape_cal{
    public static void main(String[] args){
        Circle c = new Circle(12);
        Rectangle r = new Rectangle(12,23);
        Triangle t = new Triangle(12,12);
        c.calculatearea();
        r.calculatearea();
        t.calculatearea();
    }
}




    

