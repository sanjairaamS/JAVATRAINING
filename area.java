public class area {

    // Circle
    void calculateArea(double radius) {
        double area = 3.14 * radius * radius;
        System.out.println("Circle Area: " + area);
    }
    // Rectangle
    void calculateArea(double length, double breadth) {
        double area = length * breadth;
        System.out.println("Rectangle Area: " + area);
    }
    // Square
    void calculateArea(int side) {
        int area = side * side;
        System.out.println("Square Area: " + area);
    }
    public static void main(String[] args) {
        area a = new area();
        a.calculateArea(5.0);
        a.calculateArea(10.0, 5.0);
        a.calculateArea(4);
    }
    
}
