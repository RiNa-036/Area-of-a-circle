public class MainClass {
    public static void main(String[] args) {
        Circle c1 = new Circle(5);
        System.out.println("Area of circle: " + c1.getArea());


        c1.setRadius(10);
        System.out.println("Updated area of circle: " + c1.getArea());
    }

}

