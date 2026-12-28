import java.util.Scanner;
class area1{
     double calculateArea(){
        System.out.println("Area of shape");
        return 0;
    }
}
class circle extends area1{
  double r;
  circle(double r){
    this.r =r;

  }
  @Override
    double calculateArea(){
       double area = 3.14*r*r ;
     System.out.println("Area of circle: "+area);
     return area;
  }
}
class rectangle extends area1{
    double l,br;
    rectangle(double l, double br){
        this.l = l;
        this.br=br;

    
} 
@Override
     double calculateArea(){
        double area = l*br;
        System.out.println("Area of rectangle: "+area);
        return area;
     }
    }
class triangle extends area1{
    double ba,h;
    triangle(double ba, double h){
        this.ba=ba;
        this.h=h;
        
    }
@Override
    double calculateArea(){
        double area = 0.5* ba * h;
        System.out.println("Area of triangle: "+area);
        return area;
     }}
public class shapes{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter radius of circle:");
        double r = sc.nextInt();

        System.out.println("enter length and breadth of rectangle: ");
        double l = sc.nextInt();
        double br = sc.nextInt();

        System.out.println("enter base and height of triangle: ");
        double ba = sc.nextInt();
        double h = sc.nextInt();

    
        circle c = new circle( r);
        rectangle ra = new rectangle(l, br);
        triangle t = new triangle(ba, h);

        c.calculateArea();                   
        ra.calculateArea();
        t.calculateArea(); 
    }
} 