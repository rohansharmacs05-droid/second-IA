
package vvce.second_IA;

public class App {

    // Calculate area of a circle
    public double circle(double radius) {
        return 3.14 * radius * radius;
    }

    // Calculate area of a square
    public double square(double side) {
        return side * side;
    }

    public static void main(String[] args) {

        // Hello World
        System.out.println("Hello World!");

        App obj = new App();

        // Display circle area
        System.out.println("Area of Circle = " + obj.circle(5));

        // Display square area
        System.out.println("Area of Square = " + obj.square(4));
    }
}
