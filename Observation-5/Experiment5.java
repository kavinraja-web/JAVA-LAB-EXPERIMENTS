package observation;

import java.util.Scanner;

abstract class Shape {

    abstract double calculateArea();

    static class Circle extends Shape {

        double r;

        Circle(double r) {
            this.r = r;
        }

        double calculateArea() {
            return Math.PI * r * r;
        }
    }

    static class Rectangle extends Shape {

        double l, w;

        Rectangle(double l, double w) {
            this.l = l;
            this.w = w;
        }

        double calculateArea() {
            return l * w;
        }
    }
}

public class obs5 {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter radius: ");
        double r = input.nextDouble();

        System.out.print("Enter length: ");
        double l = input.nextDouble();

        System.out.print("Enter width: ");
        double w = input.nextDouble();

        Shape circleObj = new Shape.Circle(r);
        Shape rectangleObj = new Shape.Rectangle(l, w);

        System.out.printf("Area of Circle = %.2f%n", circleObj.calculateArea());
        System.out.printf("Area of Rectangle = %.2f%n", rectangleObj.calculateArea());
        System.out.println("================");  
        System.out.println("KAVINRAJA A R");         
        System.out.println("2117250020194");         
        System.out.println("================"); 
        input.close();
    }
}